import React, { useReducer } from 'react'

const initialState = {count: 0}
const reducer = (state, action) => {
  switch (action.type) {
    case 'INCREMENT':
      return {count: state.count + 1};
    case 'DECREMENT':
      return {count: state.count - 1};
    default:
      throw new Error("The option doesn't exist");
  }
}

const App = () => {
  const [state, dispatch] = useReducer(reducer, initialState)

  return(
    <div style={{ paddingLeft: '60px' }}>
      
      <button 
        type="button" 
        onClick={() => dispatch({ type: "INCREMENT" })}> 
        + 
      </button>
      <button 
        type="button" 
        onClick={() => dispatch({ type: "DECREMENT" })}> 
        - 
      </button>
      <p>The current count is: {state.count}</p>
    </div>
  )
}

export default App
