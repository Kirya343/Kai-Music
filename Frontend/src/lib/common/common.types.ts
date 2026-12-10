export interface IPage<T> {
    content: T[];
    page: {
        totalElements: number;
        totalPages: number;
        size: number;
        number: number;
    }
}

export interface IUserFeedback {
    message: string;
    status: "success" | "info" | "warn" | "error"
}