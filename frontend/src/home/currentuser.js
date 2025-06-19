import React, { useState } from 'react';
import '../App.css';
import '../static/css/home/home.css'; 
import tokenService from '../services/token.service';
import useFetchState from '../hooks/useFetchState';

const jwt = tokenService.getLocalAccessToken();

export default function CurrentUser(){
    const [message, setMessage] = useState(null);
    const [visible, setVisible] = useState(true);
    const [data, setData] = useFetchState(
        [],
        '/api/v1/currentuser',
        jwt,
        setMessage,
        setVisible

    );

    return(
        <div>
            <h3>CurrentUser </h3>
            <br />
            <h4>{message}</h4>
        </div>
    );
}