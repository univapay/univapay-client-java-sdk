
# Checkout Recurring Token Privilege

Level of recurring-charge privilege granted to transaction tokens created under this store: `none` disallows recurring use, `bounded` allows a recurring token to be charged once per period (the token's `usage_limit`), and `infinite` allows unlimited recurring charges.

## Enumeration

`CheckoutRecurringTokenPrivilege`

## Fields

| Name |
|  --- |
| `NONE` |
| `BOUNDED` |
| `INFINITE` |

## Example

```java
import com.univapay.api.models.CheckoutRecurringTokenPrivilege;

CheckoutRecurringTokenPrivilege checkoutRecurringTokenPrivilege = CheckoutRecurringTokenPrivilege.INFINITE;
```

