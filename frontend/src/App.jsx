import { useState } from 'react'
import './App.css'

const API_BASE_URL = 'http://localhost:8080/api/tiling'

function App() {
    const [formData, setFormData] = useState({
        length: '',
        width: '',
        sideA: '',
        costA: '',
        sideB: '',
        costB: '',
        sideC: '',
        costC: ''
    })

    const [result, setResult] = useState(null)
    const [loading, setLoading] = useState(false)
    const [error, setError] = useState(null)

    const handleChange = (e) => {
        setFormData({
            ...formData,
            [e.target.name]: e.target.value
        })
    }

    const handleSubmit = async (e) => {
        e.preventDefault()
        setLoading(true)
        setError(null)
        setResult(null)

        try {
            const requestData = {
                length: parseFloat(formData.length),
                width: parseFloat(formData.width),
                tiles: [
                    { side: parseFloat(formData.sideA), cost: parseFloat(formData.costA) },
                    { side: parseFloat(formData.sideB), cost: parseFloat(formData.costB) },
                    { side: parseFloat(formData.sideC), cost: parseFloat(formData.costC) }
                ]
            }

            const response = await fetch(`${API_BASE_URL}/optimize`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(requestData)
            })

            if (!response.ok) {
                const errorData = await response.json()
                throw new Error(errorData.error || 'Failed to calculate optimization')
            }

            const data = await response.json()
            setResult(data)
        } catch (err) {
            setError(err.message)
        } finally {
            setLoading(false)
        }
    }

    return (
        <div className="app">
            <div className="container">
                <header className="header">
                    <h1>🏠 Tiling Optimizer</h1>
                    <p className="subtitle">Calculate the minimum cost to cover your room with tiles</p>
                </header>

                <main className="main">
                    <form onSubmit={handleSubmit} className="form">
                        {/* Room Dimensions */}
                        <section className="form-section">
                            <h2>Room Dimensions</h2>
                            <div className="input-row">
                                <div className="input-group">
                                    <label htmlFor="length">Length (meters)</label>
                                    <input
                                        type="number"
                                        id="length"
                                        name="length"
                                        step="0.1"
                                        min="0.1"
                                        value={formData.length}
                                        onChange={handleChange}
                                        required
                                    />
                                </div>
                                <div className="input-group">
                                    <label htmlFor="width">Width (meters)</label>
                                    <input
                                        type="number"
                                        id="width"
                                        name="width"
                                        step="0.1"
                                        min="0.1"
                                        value={formData.width}
                                        onChange={handleChange}
                                        required
                                    />
                                </div>
                            </div>
                        </section>

                        {/* Tile Specifications */}
                        <section className="form-section">
                            <h2>Tile Specifications</h2>

                            <div className="tile-input">
                                <h3>Tile A</h3>
                                <div className="input-row">
                                    <div className="input-group">
                                        <label htmlFor="sideA">Side Length (m)</label>
                                        <input
                                            type="number"
                                            id="sideA"
                                            name="sideA"
                                            step="0.1"
                                            min="0.1"
                                            value={formData.sideA}
                                            onChange={handleChange}
                                            required
                                        />
                                    </div>
                                    <div className="input-group">
                                        <label htmlFor="costA">Cost per Tile ($)</label>
                                        <input
                                            type="number"
                                            id="costA"
                                            name="costA"
                                            step="0.01"
                                            min="0.01"
                                            value={formData.costA}
                                            onChange={handleChange}
                                            required
                                        />
                                    </div>
                                </div>
                            </div>

                            <div className="tile-input">
                                <h3>Tile B</h3>
                                <div className="input-row">
                                    <div className="input-group">
                                        <label htmlFor="sideB">Side Length (m)</label>
                                        <input
                                            type="number"
                                            id="sideB"
                                            name="sideB"
                                            step="0.1"
                                            min="0.1"
                                            value={formData.sideB}
                                            onChange={handleChange}
                                            required
                                        />
                                    </div>
                                    <div className="input-group">
                                        <label htmlFor="costB">Cost per Tile ($)</label>
                                        <input
                                            type="number"
                                            id="costB"
                                            name="costB"
                                            step="0.01"
                                            min="0.01"
                                            value={formData.costB}
                                            onChange={handleChange}
                                            required
                                        />
                                    </div>
                                </div>
                            </div>

                            <div className="tile-input">
                                <h3>Tile C</h3>
                                <div className="input-row">
                                    <div className="input-group">
                                        <label htmlFor="sideC">Side Length (m)</label>
                                        <input
                                            type="number"
                                            id="sideC"
                                            name="sideC"
                                            step="0.1"
                                            min="0.1"
                                            value={formData.sideC}
                                            onChange={handleChange}
                                            required
                                        />
                                    </div>
                                    <div className="input-group">
                                        <label htmlFor="costC">Cost per Tile ($)</label>
                                        <input
                                            type="number"
                                            id="costC"
                                            name="costC"
                                            step="0.01"
                                            min="0.01"
                                            value={formData.costC}
                                            onChange={handleChange}
                                            required
                                        />
                                    </div>
                                </div>
                            </div>
                        </section>

                        <button type="submit" className="submit-btn" disabled={loading}>
                            {loading ? 'Calculating...' : 'Calculate Optimal Configuration'}
                        </button>
                    </form>

                    {/* Results */}
                    {result && (
                        <section className="results">
                            <h2>Optimization Results</h2>
                            <div className="result-grid">
                                <div className={`result-card ${result.tilesA > 0 ? 'selected' : ''}`}>
                                    <div className="result-label">Tile A Count</div>
                                    <div className="result-value">{result.tilesA}</div>
                                </div>
                                <div className={`result-card ${result.tilesB > 0 ? 'selected' : ''}`}>
                                    <div className="result-label">Tile B Count</div>
                                    <div className="result-value">{result.tilesB}</div>
                                </div>
                                <div className={`result-card ${result.tilesC > 0 ? 'selected' : ''}`}>
                                    <div className="result-label">Tile C Count</div>
                                    <div className="result-value">{result.tilesC}</div>
                                </div>
                                <div className="result-card highlight">
                                    <div className="result-label">Minimum Total Cost</div>
                                    <div className="result-value">${result.totalCost.toFixed(2)}</div>
                                </div>
                            </div>
                        </section>
                    )}

                    {/* Error Message */}
                    {error && (
                        <div className="error-message">
                            ❌ Error: {error}
                        </div>
                    )}

                    {/* Loading */}
                    {loading && (
                        <div className="loading">
                            <div className="spinner"></div>
                            <p>Calculating optimal configuration...</p>
                        </div>
                    )}
                </main>

                <footer className="footer">
                    <p>💡 Tiles can be cut, but waste is paid for. The optimizer selects the tile type with minimum total cost.</p>
                </footer>
            </div>
        </div>
    )
}

export default App
