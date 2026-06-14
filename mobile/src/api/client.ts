import * as SecureStore from 'expo-secure-store';
const API=process.env.EXPO_PUBLIC_API_URL ?? 'http://localhost:8080/api';
export async function setToken(token:string){await SecureStore.setItemAsync('token',token)} export async function getToken(){return SecureStore.getItemAsync('token')}
export async function api<T>(path:string, options:RequestInit={}):Promise<T>{const token=await getToken(); const res=await fetch(`${API}${path}`,{...options,headers:{'Content-Type':'application/json',...(token?{Authorization:`Bearer ${token}`}:{ }),...(options.headers||{})}}); if(!res.ok) throw new Error(await res.text()); return res.status===204?undefined as T:res.json();}
export const todayIso=()=>new Date().toISOString().slice(0,10);
