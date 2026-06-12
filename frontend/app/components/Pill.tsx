import type {PropsWithChildren} from "react";

export function Pill({ children, color }: PropsWithChildren<{ color: "success" | "warning" | "info" | "danger" }>) {
    const className = "block px-4 py-1 rounded-full text-sm font-medium w-fit " + {
        success: "bg-green-100 text-green-800",
        warning: "bg-yellow-100 text-yellow-800",
        info: "bg-blue-100 text-blue-800",
        danger: "bg-red-100 text-red-800"
    }[color];

    return <span className={className}>{children}</span>
}