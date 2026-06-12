import type {PropsWithChildren} from "react";

export function PageWrapper({children, title}: PropsWithChildren<{ title: string }>) {
    return <div className="px-6 py-12">
        <h1 className="text-3xl font-bold mb-8">{title}</h1>
        {children}
    </div>
}
