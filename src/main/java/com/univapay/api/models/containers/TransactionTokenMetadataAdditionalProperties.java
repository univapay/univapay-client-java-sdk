/*
 * UnivapayClientSdk
 *
 * This file was automatically generated for Univapay by APIMATIC v3.0 ( https://www.apimatic.io ).
 */

package com.univapay.api.models.containers;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.univapay.api.ApiHelper;
import io.apimatic.core.annotations.TypeCombinator.TypeCombinatorCase;
import io.apimatic.core.annotations.TypeCombinator.TypeCombinatorStringCase;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * This is a container class for any-of types.
 */
@JsonDeserialize(using = TransactionTokenMetadataAdditionalProperties.TransactionTokenMetadataAdditionalPropertiesDeserializer.class)
public abstract class TransactionTokenMetadataAdditionalProperties {
    
    /**
     * This is String case.
     * @param string String value for string.
     * @return The StringCase object.
     */
    public static TransactionTokenMetadataAdditionalProperties fromString(String string) {
        return string == null ? null : new StringCase(string);
    }

    /**
     * This is Number case.
     * @param number int value for number.
     * @return The NumberCase object.
     */
    public static TransactionTokenMetadataAdditionalProperties fromNumber(int number) {
        return new NumberCase(number);
    }

    /**
     * This is Precision case.
     * @param precision double value for precision.
     * @return The PrecisionCase object.
     */
    public static TransactionTokenMetadataAdditionalProperties fromPrecision(double precision) {
        return new PrecisionCase(precision);
    }

    /**
     * This is Boolean case.
     * @param mBoolean boolean value for mBoolean.
     * @return The BooleanCase object.
     */
    public static TransactionTokenMetadataAdditionalProperties fromBoolean(boolean mBoolean) {
        return new BooleanCase(mBoolean);
    }

    /**
     * This is List of GenericMetadataArrayItem case.
     * @param listOfGenericMetadataArrayItem List of GenericMetadataArrayItem value for listOfGenericMetadataArrayItem.
     * @return The ListOfGenericMetadataArrayItemCase object.
     */
    public static TransactionTokenMetadataAdditionalProperties fromListOfGenericMetadataArrayItem(
            List<GenericMetadataArrayItem> listOfGenericMetadataArrayItem) {
        return listOfGenericMetadataArrayItem == null ? null : new ListOfGenericMetadataArrayItemCase(listOfGenericMetadataArrayItem);
    }

    /**
     * Method to match from the provided any-of cases.
     * @param <R> The type to return after applying callback.
     * @param cases The any-of type cases callback.
     * @return The any-of matched case.
     */
    public abstract <R> R match(Cases<R> cases);

    /**
     * This is interface for any-of cases.
     * @param <R> The type to return after applying callback.
     */
    public interface Cases<R> {
        R string(String string);

        R number(int number);

        R precision(double precision);

        R mBoolean(boolean mBoolean);

        R listOfGenericMetadataArrayItem(List<GenericMetadataArrayItem> listOfGenericMetadataArrayItem);
    }

    /**
     * This is a implementation class for StringCase.
     */
    @JsonDeserialize(using = JsonDeserializer.None.class)
    @TypeCombinatorStringCase
    @TypeCombinatorCase(type = "String")
    private static class StringCase extends TransactionTokenMetadataAdditionalProperties {

        @JsonValue
        private String string;

        StringCase(String string) {
            this.string = string;
        }

        @Override
        public <R> R match(Cases<R> cases) {
            return cases.string(this.string);
        }

        @JsonCreator
        private StringCase(JsonNode jsonNode) throws IOException {
            if (jsonNode.isTextual()) {
                this.string = ApiHelper.deserialize(jsonNode, String.class);
            } else {
                throw new IllegalArgumentException();
            }
        }

        @Override
        public String toString() {
            return string.toString();
        }
    }

    /**
     * This is a implementation class for NumberCase.
     */
    @JsonDeserialize(using = JsonDeserializer.None.class)
    @TypeCombinatorCase(type = "int")
    private static class NumberCase extends TransactionTokenMetadataAdditionalProperties {

        @JsonValue
        private int number;

        NumberCase(int number) {
            this.number = number;
        }

        @Override
        public <R> R match(Cases<R> cases) {
            return cases.number(this.number);
        }

        @JsonCreator
        private NumberCase(JsonNode jsonNode) throws IOException {
            if (jsonNode.isInt()) {
                this.number = ApiHelper.deserialize(jsonNode, Integer.class);
            } else {
                throw new IllegalArgumentException();
            }
        }

        @Override
        public String toString() {
            return String.valueOf(number);
        }
    }

    /**
     * This is a implementation class for PrecisionCase.
     */
    @JsonDeserialize(using = JsonDeserializer.None.class)
    @TypeCombinatorCase(type = "double")
    private static class PrecisionCase extends TransactionTokenMetadataAdditionalProperties {

        @JsonValue
        private double precision;

        PrecisionCase(double precision) {
            this.precision = precision;
        }

        @Override
        public <R> R match(Cases<R> cases) {
            return cases.precision(this.precision);
        }

        @JsonCreator
        private PrecisionCase(JsonNode jsonNode) throws IOException {
            if (jsonNode.isDouble()) {
                this.precision = ApiHelper.deserialize(jsonNode, Double.class);
            } else {
                throw new IllegalArgumentException();
            }
        }

        @Override
        public String toString() {
            return String.valueOf(precision);
        }
    }

    /**
     * This is a implementation class for BooleanCase.
     */
    @JsonDeserialize(using = JsonDeserializer.None.class)
    @TypeCombinatorCase(type = "boolean")
    private static class BooleanCase extends TransactionTokenMetadataAdditionalProperties {

        @JsonValue
        private boolean mBoolean;

        BooleanCase(boolean mBoolean) {
            this.mBoolean = mBoolean;
        }

        @Override
        public <R> R match(Cases<R> cases) {
            return cases.mBoolean(this.mBoolean);
        }

        @JsonCreator
        private BooleanCase(JsonNode jsonNode) throws IOException {
            if (jsonNode.isBoolean()) {
                this.mBoolean = ApiHelper.deserialize(jsonNode, Boolean.class);
            } else {
                throw new IllegalArgumentException();
            }
        }

        @Override
        public String toString() {
            return String.valueOf(mBoolean);
        }
    }
    // PATCHED (saved customization): the generator names this case positionally, `Case4`,
    // because the list element is a $ref'd type rather than a primitive. Renamed for
    // consistency with the sibling cases. Private — no consumer impact.

    /**
     * This is a implementation class for ListOfGenericMetadataArrayItemCase.
     */
    @JsonDeserialize(using = JsonDeserializer.None.class)
    @TypeCombinatorCase(type = "List<GenericMetadataArrayItem>")
    private static class ListOfGenericMetadataArrayItemCase extends TransactionTokenMetadataAdditionalProperties {

        @JsonValue
        private List<GenericMetadataArrayItem> listOfGenericMetadataArrayItem;

        ListOfGenericMetadataArrayItemCase(List<GenericMetadataArrayItem> listOfGenericMetadataArrayItem) {
            this.listOfGenericMetadataArrayItem = listOfGenericMetadataArrayItem;
        }

        @Override
        public <R> R match(Cases<R> cases) {
            return cases.listOfGenericMetadataArrayItem(this.listOfGenericMetadataArrayItem);
        }

        @JsonCreator
        private ListOfGenericMetadataArrayItemCase(JsonNode jsonNode) throws IOException {
            this.listOfGenericMetadataArrayItem = ApiHelper.deserializeArray(jsonNode,
                GenericMetadataArrayItem[].class);
        }

        @Override
        public String toString() {
            return listOfGenericMetadataArrayItem.toString();
        }
    }

    /**
     * This is a custom deserializer class for TransactionTokenMetadataAdditionalProperties.
     */
    protected static class TransactionTokenMetadataAdditionalPropertiesDeserializer
            extends JsonDeserializer<TransactionTokenMetadataAdditionalProperties> {

        @Override
        public TransactionTokenMetadataAdditionalProperties deserialize(JsonParser jp, DeserializationContext ctxt)
                throws IOException, JsonProcessingException {
            ObjectCodec oc = jp.getCodec();
            JsonNode node = oc.readTree(jp);
            return ApiHelper.deserialize(node, Arrays.asList(StringCase.class, NumberCase.class,
                    PrecisionCase.class, BooleanCase.class, ListOfGenericMetadataArrayItemCase.class), false);
        }
    }

}
