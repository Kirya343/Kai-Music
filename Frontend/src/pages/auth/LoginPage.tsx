import { api, IUserFeedback } from "@common"
import { Link, useNavigate } from "react-router-dom";
import { useState } from "react";
import AuthLayout from "@/components/layout/AuthLayout/AuthLayout";

const LoginPage = () => {

    const params = new URLSearchParams(window.location.search);
    const navigate = useNavigate();
    const redirect = params.get("redirect") || `/`;
    const [email, setEmail] = useState<string>('');
    const [password, setPassword] = useState<string>('');
    const [feedBack, setFeedBack] = useState<IUserFeedback | "loading" | null>(null);

    function validateEmail(name: string) {
        if (!name) {
            setFeedBack({ message: "Enter email", status: "warn"});
            return false;
        }
        return true;
    }

    function validatePassword(password: string) {

        if (!password) {
            setFeedBack({ message: "Enter password", status: "warn"});
            return false;
        }
        return true;
    }

    const handleLogin = async () => {

        if (!validateEmail(email)) return;
        if (!validatePassword(password)) return;

        // Добавляем redirect к ссылке OAuth encodeURIComponent(redirect)
        const data = {
            email,
            password
        }

        try {
            setFeedBack("loading");
            const res = await api.post("/auth/login", data);
            setFeedBack({
                message: res.data.message,
                status: res.data.success == true ? "success" : "error"
            });

            if (res.data.success == true) {
                setTimeout(() => {
                    navigate(`/login/success?redirect=${encodeURIComponent(redirect)}`)
                }, 1500);
            }
        } catch (e) {
            setFeedBack({ message: String(e), status: "warn"});
        }
    };

    return (
        <AuthLayout
            title={"Login"}
            feedBack={feedBack}
            inputs={(
                <>
                    <input 
                        data-testid="email"
                        type="text"
                        placeholder="Email" 
                        value={email} 
                        onChange={(e) => setEmail(e.target.value)}
                    />
                    <input 
                        data-testid="password"
                        type="password" 
                        placeholder="Password" 
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                    />
                    <button 
                        className="btn" 
                        onClick={handleLogin}
                        data-testid="login-button"
                    >Sign In</button>
                </>
            )}
            links={(<Link to="/register">Sign up</Link>)}
        />
    );
};

export default LoginPage;