
# Webhook Active Filter

Filter webhooks by active status. A webhook stopped after failed deliveries is `inactive`.

## Enumeration

`WebhookActiveFilter`

## Fields

| Name |
|  --- |
| `ACTIVE` |
| `INACTIVE` |
| `ALL` |

## Example

```java
import com.univapay.api.models.WebhookActiveFilter;

WebhookActiveFilter webhookActiveFilter = WebhookActiveFilter.ACTIVE;
```

