Assessment A

Inventory Search API + UI
Search Logic

The backend uses in-memory inventory data.

Product name → partial + case-insensitive match

Category → exact ignore-case match
Price → min/max numeric filter  
Multiple filters are combined using AND logic
If no filters are provided → all records returned
Edge Cases Handled
Empty query parameters ignored
Invalid price range rejected
No matches returns empty list
Performance Improvement for Large Dataset

For large datasets I would:

Move data to a database

Add indexes on:

product_name
category
price

Use pagination + limit/offset
Add full-text search index for name matching
Add caching layer (Redis)

------------------------------------------------------------------------

Assessment B

Database Schema

Two tables:

Suppliers
id (PK)
name
city

Inventory
id (PK)
supplier_id (FK)
product_name
quantity
price
Relationship: One supplier has many inventory items using foreign key.


Validation Rules

Inventory must reference valid supplier
Quantity ≥ 0
Price > 0
Enforced in service layer + entity validation

Optimization Suggestion

Add indexes:

CREATE INDEX idx_supplier_id ON inventory(supplier_id);
CREATE INDEX idx_product_name ON inventory(product_name);

Improves:

join speed
grouped queries
supplier filtering
