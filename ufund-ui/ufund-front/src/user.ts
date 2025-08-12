import { Need } from './app/Need';

export interface User {
    username: string;
    isManager: boolean;
    fundingBasket: Need[];
}
