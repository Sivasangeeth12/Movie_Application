import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'
import Button from '@mui/material/Button';
import Stack from '@mui/material/Stack';
import HomePage from './components/HomePage';
import Movies_To_User from './components/Movies_To_User';
import NavigationBar from './components/NavigationBar'
import MovieModal from './components/MovieModal';
import Login from './components/Login';
import { Route, Routes } from 'react-router-dom';
function App() {
  const [count, setCount] = useState(0)

  return (
    <>
      <div>
         <Routes>
              <Route path="/" element={<Login/>}></Route>
              <Route path="/movieDetails" element={<Movies_To_User/>} > </Route>
         </Routes>
          

      </div>
    </>
  )
}

export default App
