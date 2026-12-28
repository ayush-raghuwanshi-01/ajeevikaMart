# Admin / department API response contract

Same outer envelope as storefront:

```json
{
  "status": true,
  "message": "Human-readable message",
  "data": null
}
```

## Reports (Spring Page)

`data` is `PageData`:

```json
{
  "status": true,
  "message": "Report fetched successfully",
  "data": {
    "content": [],
    "page": 0,
    "size": 20,
    "totalElements": 100,
    "totalPages": 5
  }
}
```

## DataTables admin grids

Do **not** put `aaData` at HTTP root. Nest under `data`:

```json
{
  "status": true,
  "message": "Data fetched successfully",
  "data": {
    "aaData": [],
    "iTotalRecords": 0,
    "iTotalDisplayRecords": 0
  }
}
```

## Shared filters (demography / units / warehouses)

- District/block demography: `ApiResponse` + `DataTableData` (`aaData` under `data`).
- Units: `ApiResponse` + `data` as array.
- Warehouses + admin inventory lists: `ApiResponse` + `PageData`.
- `GET /api/inventory?forStorefront=true` stays enveloped the same way; sellable filter must not change.

## Scope

- In: React admin `/department/**`, `/reports/**`, FAQ CUD, demography/blocks/units, warehouses, admin inventory lists, SHG product mapping grids, activity/category dropdowns.
- Flutter storefront: same envelope via `ApiResponseHelper` / `ApiService._payload`.
- Out: JSP view returns (HTML). Never weaken `forStorefront` inventory filter behaviour.
