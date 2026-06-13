import { type RouteConfig, index, route } from "@react-router/dev/routes";

export default [
  index("routes/index.tsx"),
  route("/products/new", "routes/products/new.tsx"),
  route("/products/:id", "routes/products/index.tsx"),
  route("/products/:id/edit", "routes/products/edit.tsx"),
  route("/products/:id/covers/new", "routes/products/covers/new.tsx"),
  route(
    "/products/:id/covers/:coverId/edit",
    "routes/products/covers/edit.tsx",
  ),
] satisfies RouteConfig;
