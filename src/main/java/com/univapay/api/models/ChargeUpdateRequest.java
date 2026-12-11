/*
 * UnivapayClientSdk
 *
 * This file was automatically generated for Univapay by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package com.univapay.api.models;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonSetter;
import io.apimatic.core.types.AdditionalProperties;
import io.apimatic.core.utilities.ConversionHelper;
import java.util.Map;

/**
 * This is a model class for ChargeUpdateRequest type.
 */
public class ChargeUpdateRequest {
    private GenericMetadata metadata;
    private AdditionalProperties<Object> additionalProperties = 
            new AdditionalProperties<Object>(this.getClass());

    /**
     * Default constructor.
     */
    public ChargeUpdateRequest() {
    }

    /**
     * Initialization constructor.
     * @param  metadata  GenericMetadata value for metadata.
     */
    public ChargeUpdateRequest(
            GenericMetadata metadata) {
        this.metadata = metadata;
    }

    /**
     * Getter for Metadata.
     * A free-form dictionary for custom metadata (for example `order_id`). Reserved keys:
     * `univapay-name` (consumer name) and `univapay-phone-number` (consumer phone number), passed
     * to payment processors that require them (e.g., konbini, bank transfer). Values that look like
     * numbers may be returned as numbers, even when sent as strings, so read every value as
     * `GenericMetadataValue`.
     * @return Returns the GenericMetadata
     */
    @JsonGetter("metadata")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public GenericMetadata getMetadata() {
        return metadata;
    }

    /**
     * Setter for Metadata.
     * A free-form dictionary for custom metadata (for example `order_id`). Reserved keys:
     * `univapay-name` (consumer name) and `univapay-phone-number` (consumer phone number), passed
     * to payment processors that require them (e.g., konbini, bank transfer). Values that look like
     * numbers may be returned as numbers, even when sent as strings, so read every value as
     * `GenericMetadataValue`.
     * @param metadata Value for GenericMetadata
     */
    @JsonSetter("metadata")
    public void setMetadata(GenericMetadata metadata) {
        this.metadata = metadata;
    }

    /**
     * Hidden method for the serialization of additional properties.
     * @return The map of additionally set properties.
     */
    @JsonAnyGetter
    private Map<String, Object> getAdditionalProperties() {
        return additionalProperties.getAdditionalProperties();
    }

    /**
     * Hidden method for the de-serialization of additional properties.
     * @param name The name of the additional property.
     * @param value The Object value of the additional property.
     */
    @JsonAnySetter
    private void setAdditionalProperties(String name, Object value) {
        additionalProperties.setAdditionalProperty(name,
                ConversionHelper.convertToSimpleType(value,
                        x -> x),
                true);
    }

    /**
     * Getter for the value of additional properties based on provided property name.
     * @param name The name of the additional property.
     * @return Either the Object property value or null if not exist.
     */
    
    public Object getAdditionalProperty(String name) {
        return additionalProperties.getAdditionalProperty(name);
    }

    /**
     * Converts this ChargeUpdateRequest into string format.
     * @return String representation of this class
     */
    @Override
    public String toString() {
        return "ChargeUpdateRequest [" + "metadata=" + metadata + ", additionalProperties="
                + additionalProperties + "]";
    }

    /**
     * Builds a new {@link ChargeUpdateRequest.Builder} object.
     * Creates the instance with the state of the current model.
     * @return a new {@link ChargeUpdateRequest.Builder} object
     */
    public Builder toBuilder() {
        Builder builder = new Builder()
                .metadata(getMetadata());
        builder.additionalProperties = additionalProperties;
        return builder;
    }

    /**
     * Class to build instances of {@link ChargeUpdateRequest}.
     */
    public static class Builder {
        private GenericMetadata metadata;
        private AdditionalProperties<Object> additionalProperties =
                new AdditionalProperties<Object>();



        /**
         * Setter for metadata.
         * @param  metadata  GenericMetadata value for metadata.
         * @return Builder
         */
        public Builder metadata(GenericMetadata metadata) {
            this.metadata = metadata;
            return this;
        }

        /**
         * Setter for additional property that are not in model fields.
         * @param name The name of the additional property.
         * @param value The Object value of the additional property.
         * @return Builder.
         */
        public Builder additionalProperty(String name, Object value) {
            this.additionalProperties.setAdditionalProperty(name, value);
            return this;
        }

        /**
         * Builds a new {@link ChargeUpdateRequest} object using the set fields.
         * @return {@link ChargeUpdateRequest}
         */
        public ChargeUpdateRequest build() {
            ChargeUpdateRequest model =
                    new ChargeUpdateRequest(metadata);
            model.additionalProperties = additionalProperties;
            return model;
        }
    }
}
