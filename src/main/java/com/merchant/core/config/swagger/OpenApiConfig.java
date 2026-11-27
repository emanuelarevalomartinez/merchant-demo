package com.merchant.core.config.swagger;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.media.Content;
import io.swagger.v3.oas.models.media.MediaType;
import io.swagger.v3.oas.models.media.Schema;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.responses.ApiResponses;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        Schema<?> errorSchema = new Schema<>()
                .type("object")
                .addProperty("status", new Schema<>().type("integer").example(400))
                .addProperty("type", new Schema<>().type("string").example("BUSINESS_ERROR"))
                .addProperty("message", new Schema<>().type("string").example("An error occurred processing the request"))
                .addProperty("code", new Schema<>().type("string").example("BUSINESS_EXCEPTION"))
                .addProperty("data", new Schema<>().type("object").nullable(true))
                .addProperty("details", new Schema<>().type("object").nullable(true));

        Schema<?> validationSchema = new Schema<>()
                .type("object")
                .addProperty("status", new Schema<>().type("integer").example(400))
                .addProperty("type", new Schema<>().type("string").example("ValidationError"))
                .addProperty("message", new Schema<>().type("string").example("The submitted data is not valid"))
                .addProperty("code", new Schema<>().type("string").example("VALIDATION_EXCEPTION"))
                .addProperty("data", new Schema<>().type("object").nullable(true))
                .addProperty("details", new Schema<>().type("object")
                        .addProperty("errors", new Schema<>().type("array")
                                .items(new Schema<>().type("object")
                                        .addProperty("field", new Schema<>().type("string"))
                                        .addProperty("message", new Schema<>().type("string")))));

        return new OpenAPI()
                .info(new Info()
                        .title("Merchant Demo API")
                        .description("REST API for the merchant e-commerce demo. " +
                                "Includes modules for authentication, users, products, inventory, " +
                                "orders, customers, sellers, shipments and reports.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Merchant Team")
                                .email("support@merchant.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0"))
                )
                .addSecurityItem(new SecurityRequirement().addList("JavaBearerAuth"))
                .components(new Components()
                        .addSecuritySchemes("JavaBearerAuth",
                                new SecurityScheme()
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .description("JWT access token obtained from /auth/login")
                        )
                        .addSchemas("ErrorResponse", errorSchema)
                        .addSchemas("ValidationErrorResponse", validationSchema)
                );
    }

    @Bean
    public OpenApiCustomizer globalErrorResponsesCustomizer() {
        return openApi -> {
            if (openApi.getPaths() == null) return;
            openApi.getPaths().forEach((path, pathItem) -> pathItem.readOperations().forEach(operation -> {
                if (operation.getTags() == null || operation.getTags().isEmpty()) {
                    String tag = path.startsWith("/") ? path.substring(1).split("/")[0] : path;
                    operation.setTags(java.util.List.of(capitalize(tag)));
                }
                if (operation.getSummary() == null || operation.getSummary().isBlank()) {
                    String method = operation.getOperationId() != null ? operation.getOperationId() : path;
                    operation.setSummary("Endpoint " + method);
                }
                if (operation.getDescription() == null || operation.getDescription().isBlank()) {
                    operation.setDescription("Auto-documented endpoint for " + path);
                }
                ApiResponses responses = operation.getResponses();
                if (responses == null) {
                    responses = new ApiResponses();
                    operation.setResponses(responses);
                }
                addResponseIfMissing(responses, "400", "Bad Request - invalid input data", "#/components/schemas/ValidationErrorResponse");
                addResponseIfMissing(responses, "401", "Unauthorized - missing or invalid JWT", "#/components/schemas/ErrorResponse");
                addResponseIfMissing(responses, "403", "Forbidden - insufficient permissions", "#/components/schemas/ErrorResponse");
                addResponseIfMissing(responses, "404", "Not Found - resource does not exist", "#/components/schemas/ErrorResponse");
                addResponseIfMissing(responses, "409", "Conflict - business rule violation", "#/components/schemas/ErrorResponse");
                addResponseIfMissing(responses, "500", "Internal Server Error", "#/components/schemas/ErrorResponse");
            }));
        };
    }

    private String capitalize(String value) {
        if (value == null || value.isBlank()) return "General";
        return value.substring(0, 1).toUpperCase() + value.substring(1);
    }

    private void addResponseIfMissing(ApiResponses responses, String code, String description, String schemaRef) {
        if (responses.containsKey(code)) return;
        ApiResponse response = new ApiResponse()
                .description(description)
                .content(new Content().addMediaType("application/json",
                        new MediaType().schema(new Schema<>().$ref(schemaRef))));
        responses.addApiResponse(code, response);
    }
}