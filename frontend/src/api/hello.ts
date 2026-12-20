import type { Hello } from '../models/hello'
import { apiGet } from './client'

export const fetchHello = () => apiGet<Hello>('/hello')
