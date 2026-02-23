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
function App() {
  const [count, setCount] = useState(0)

  return (
    <>
      <div>
          {/* <HomePage/> */}
          {/* <Movies_To_User/> */}
          <NavigationBar/>
          <Movies_To_User/>
          {/* <MovieModal/> */}
      </div>
    </>
  )
}

export default App
