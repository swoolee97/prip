import axios from "axios";

const refreshInstance = axios.create({
  baseURL: "http://localhost:8080",
  withCredentials: true, // 쿠키 전송 허용
});

// 인터셉터를 추가하지 않음
export default refreshInstance;
