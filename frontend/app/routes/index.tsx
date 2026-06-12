import type { Route } from "./+types/index";

export function meta({}: Route.MetaArgs) {
  return [
    { title: "Safehaven Admin - Insurance products" },
  ];
}

export default function Index() {
  return null;
}
