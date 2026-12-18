
# Subscription Three Ds Mode

3-D Secure authentication mode applied to the subscription's payments. `provided` indicates externally supplied MPI authentication data was used.

## Enumeration

`SubscriptionThreeDsMode`

## Fields

| Name |
|  --- |
| `NORMAL` |
| `REQUIRE` |
| `FORCE` |
| `PROVIDED` |

## Example

```java
import com.univapay.api.models.SubscriptionThreeDsMode;

SubscriptionThreeDsMode subscriptionThreeDsMode = SubscriptionThreeDsMode.FORCE;
```

