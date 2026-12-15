
# Token Response Qr Merchant Data

Token Response Qr Merchant Data schema.

*This model accepts additional fields of type Object.*

## Structure

`TokenResponseQrMerchantData`

## Fields

| Name | Type | Tags | Description | Getter | Setter |
|  --- | --- | --- | --- | --- | --- |
| `QrImageUrl` | `String` | Required | QR code payload for the consumer to scan. | String getQrImageUrl() | setQrImageUrl(String qrImageUrl) |
| `Brand` | `String` | Optional | The QR-MPM brand this code was generated for. | String getBrand() | setBrand(String brand) |
| `AdditionalProperties` | `Map<String, Object>` | Optional | - | Object getAdditionalProperty(String key) | additionalProperty(String key, Object value) |

## Example

```java
import com.univapay.api.models.TokenResponseQrMerchantData;

TokenResponseQrMerchantData tokenResponseQrMerchantData = new TokenResponseQrMerchantData.Builder(
    "71001234567890202604141200450"
)
.brand("pay_pay_merchant")
.build();
```

