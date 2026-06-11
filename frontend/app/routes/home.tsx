import type { Route } from "./+types/home";
import { Welcome } from "../welcome/welcome";
import {InsuranceProductService} from "~/services/InsuranceProductService";

export function meta({}: Route.MetaArgs) {
  return [
    { title: "New React Router App" },
    { name: "description", content: "Welcome to React Router!" },
  ];
}

export default function Home() {
  InsuranceProductService.getAllInsuranceProducts().then(console.log)
  return <Welcome />;
}
