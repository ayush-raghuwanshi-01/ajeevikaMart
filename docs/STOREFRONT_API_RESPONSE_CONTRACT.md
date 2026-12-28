# Storefront API response contract

## Envelope

```json
{
  "status": true,
  "message": "Human-readable message",
  "data": null
}
```

| Field | Type | Rules |
|-------|------|--------|
| `status` | boolean | `true` success, `false` error — never string |
| `message` | string | Safe client message |
| `data` | object \| array \| null | List for collections; object for detail/page; null on errors |

## Pagination

```json
{
  "status": true,
  "message": "Data fetched successfully",
  "data": {
    "content": [],
    "page": 0,
    "size": 20,
    "totalElements": 0,
    "totalPages": 0
  }
}
```

## Errors

Same envelope with HTTP status (400/401/403/404/500). `data` is usually `null`.

## Scope

Storefront (Flutter + React ecommerce) complete. Admin/department/reports: see [`ADMIN_API_RESPONSE_CONTRACT.md`](ADMIN_API_RESPONSE_CONTRACT.md).
