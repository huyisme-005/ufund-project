import { Need } from "./Need";

export interface User {
    username: string;
    password: string;
    isManager: boolean;
    fundingBasket: Need[];
}