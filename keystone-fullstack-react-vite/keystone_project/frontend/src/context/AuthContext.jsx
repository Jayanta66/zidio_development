import {createContext,useContext,useEffect,useState} from 'react';
import {api,setToken,getToken} from '../services/api';
const AuthContext=createContext(null);
export function AuthProvider({children}){
 const [user,setUser]=useState(null); const [loading,setLoading]=useState(!!getToken());
 useEffect(()=>{ if(!getToken()){setLoading(false);return;} api('/api/user_auth/me').then(setUser).catch(()=>{setToken(null);setUser(null)}).finally(()=>setLoading(false)); },[]);
 const login=async(credentials)=>{const token=await api('/api/user_auth/login',{method:'POST',body:JSON.stringify(credentials)});setToken(typeof token==='string'?token:token?.token);const profile=await api('/api/user_auth/me');setUser(profile);return profile;};
 const register=async(payload)=>api('/api/user_auth/register',{method:'POST',body:JSON.stringify(payload)});
 const logout=async()=>{try{await api('/api/user_auth/logout',{method:'POST'});}catch{}setToken(null);setUser(null)};
 return <AuthContext.Provider value={{user,loading,login,register,logout}}>{children}</AuthContext.Provider>
}
export const useAuth=()=>useContext(AuthContext);
