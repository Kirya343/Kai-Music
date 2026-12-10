import { useEffect, useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import { useAuth } from "@user";
import { api, getValidationErrors, IUserFeedback } from "@common";
import AuthLayout from "@/components/layout/AuthLayout/AuthLayout";

const RegisterPage = () => {

    const { loadUser } = useAuth();
    const params = new URLSearchParams(window.location.search);
    const redirect = params.get("redirect") || `/`;
    const navigate = useNavigate();

    const [name, setName] = useState<string>('');
    const [email, setEmail] = useState<string>('');
    const [password, setPassword] = useState<string>('');
    const [passwordConfirm, setPasswordConfirm] = useState<string>('');
    const [feedBack, setFeedBack] = useState<IUserFeedback | "loading" | null>(null);

    useEffect(() => {
        loadUser();
    }, [loadUser]);

    const register = async () => {

        if (!validateEmail(email)) return;
        if (!validateName(name)) return;
        if (!validatePassword(password)) return;

        // Добавляем redirect к ссылке OAuth encodeURIComponent(redirect)
        const data = { email, name, password }

        try {
            setFeedBack("loading")
            const res = await api.post("/auth/register", data);
            setFeedBack({
                message: res.data.message,
                status: res.data.status == true ? "success" : "error"
            });

            if (res.data.success == true) {
                setTimeout(() => {
                    navigate(`/login/success?redirect=${encodeURIComponent(redirect)}`)
                }, 1500);
            }
        } catch (error) {
            setFeedBack({ 
                message: Object.values(getValidationErrors(error))[0], 
                status: "error"
            });
        }
    };

    function validateEmail(email: string) {

        const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

        if (!email) {
            setFeedBack({ message: "Enter email", status: "warn"});
            return false;
        }

        if (!emailRegex.test(email)) {
            setFeedBack({ message: "This doesn't look like an email", status: "warn"});
            return false;
        }
        return true;
    }

    function validateName(name: string) {
        if (!name) {
            setFeedBack({ message: "Enter name", status: "warn"});
            return false;
        }
        const pattern = /^[A-Za-z0-9_]{3,16}$/;
        if(!pattern.test(name.trim())) {
            setFeedBack({ message: "The name can only contain Latin letters and numbers", status: "warn"});
            return true;
        }
        return true;
    }

    function validatePassword(password: string) {

        if (!password) {
            setFeedBack({ message: "Enter Password", status: "warn"});
            return false;
        }

        if (password.length < 8) {
            setFeedBack({ message: "The password must be at least 8 characters long", status: "warn"});
            return false;
        }

        if (password != passwordConfirm) {
            setFeedBack({ message: "The passwords do not match", status: "warn"});
            return false;
        }
        return true;
    }

    return (
        <AuthLayout
            title={"Register"}
            feedBack={feedBack}
            inputs={(
                <>
                    <input 
                        type="text"
                        data-testid="name"
                        placeholder="Your name" 
                        value={name} 
                        onChange={(e) => setName(e.target.value)}
                    />
                    <input 
                        type="text"
                        data-testid="email"
                        placeholder="Email" 
                        value={email} 
                        onChange={(e) => setEmail(e.target.value)}
                    />
                    <input 
                        type="password" 
                        data-testid="password"
                        placeholder="Password" 
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                    />
                    <input 
                        type="password"
                        data-testid="repeat-password" 
                        placeholder="Repeat password" 
                        value={passwordConfirm}
                        onChange={(e) => setPasswordConfirm(e.target.value)}
                    />
                    <button 
                        className="btn" 
                        onClick={register}
                        data-testid="register-button"
                    >Sign Up</button>
                </>
            )}
            links={(<Link to="/login">Sign In</Link>)}
        />
    );
};

export default RegisterPage;