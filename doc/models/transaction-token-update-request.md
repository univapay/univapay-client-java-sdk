
# Transaction Token Update Request

Request payload for updating a transaction token.

*This model accepts additional fields of type Object.*

## Structure

`TransactionTokenUpdateRequest`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `Email` | `String` | Optional | Customer email address. | String getEmail() | setEmail(String email) |
| `Metadata` | [`GenericMetadata`](../../doc/models/generic-metadata.md) | Optional | A free-form dictionary for custom metadata (for example `order_id`). Reserved keys: `univapay-name` (consumer name) and `univapay-phone-number` (consumer phone number), passed to payment processors that require them (e.g., konbini, bank transfer). Values that look like numbers may be returned as numbers, even when sent as strings, so read every value as `GenericMetadataValue`. | GenericMetadata getMetadata() | setMetadata(GenericMetadata metadata) |
| `Data` | [`TransactionTokenUpdateRequestData`](../../doc/models/transaction-token-update-request-data.md) | Optional | Transaction Token Update Request Data schema. | TransactionTokenUpdateRequestData getData() | setData(TransactionTokenUpdateRequestData data) |
| `AdditionalProperties` | `Map<String, Object>` | Optional | - | Object getAdditionalProperty(String key) | additionalProperty(String key, Object value) |

## Example

```java
import com.univapay.api.models.GenericMetadata;
import com.univapay.api.models.TransactionTokenUpdateRequest;
import com.univapay.api.models.TransactionTokenUpdateRequestData;
import com.univapay.api.models.containers.GenericMetadataValue;

TransactionTokenUpdateRequest transactionTokenUpdateRequest = new TransactionTokenUpdateRequest.Builder()
    .email("new_email@test.com")
    .metadata(new GenericMetadata.Builder()
        .orderId(GenericMetadataValue.fromString(
            "12345"
        ))
        .build())
    .data(new TransactionTokenUpdateRequestData.Builder()
        .cvv("123")
        .cardholder("TARO YAMADA")
        .expMonth(12)
        .expYear(2028)
        .build())
    .build();
```

