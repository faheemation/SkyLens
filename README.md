# SkyLens - Weather Insight Application

SkyLens is a personalized weather insight application that leverages NASA Earth observation data to help users assess the likelihood of extreme or uncomfortable weather for any location and date — even months in advance.

## 🌟 Features

### Core Functionality
- **Location Selection**: Search or drop a pin on the map to select any location worldwide
- **Date Planning**: Choose specific dates for future weather planning (months ahead)
- **Weather Conditions**: Select from 5 weather conditions:
  - Very Hot ☀️
  - Very Cold ❄️
  - Very Windy 💨
  - Very Wet 💧
  - Very Uncomfortable 😰

### Data Visualization
- **Probability Display**: Large, clear percentage display with color-coded risk levels
- **Bell Curve Chart**: Visual distribution of weather probability
- **Heat Map**: Geographic visualization of weather risk
- **Trend Analysis**: Historical data showing weather patterns over decades
- **Interactive Dashboard**: Clean, modern UI with intuitive navigation

### Data Export
- **CSV Export**: Download weather data in CSV format for analysis
- **JSON Export**: Export structured data with metadata for integration
- **NASA Data Attribution**: All exports include proper data source references

## 🛠 Technical Stack

### Frontend (Android)
- **Kotlin** with Jetpack Compose
- **Material Design 3** for modern UI components
- **Navigation Component** for screen navigation
- **ViewModel** with StateFlow for state management
- **Coroutines** for asynchronous operations

### Data Integration
- **NASA POWER API** for climate and solar data
- **Retrofit** for API communication
- **Gson** for JSON parsing
- **Mock Data** for development and testing

### Architecture
- **MVVM Pattern** with clean separation of concerns
- **Repository Pattern** for data abstraction
- **Composable UI** for reactive user interface

## 📱 Screenshots

The app features a clean, modern interface with:
- Location search and map selection
- Date picker for future planning
- Weather condition chips with icons
- Large probability display with visualizations
- Historical trend analysis charts
- Data export functionality

## 🚀 Getting Started

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK 24+ (Android 7.0)
- Kotlin 1.8+

### Installation
1. Clone the repository
2. Open in Android Studio
3. Sync Gradle files
4. Run on device or emulator

### API Setup
To use real NASA data (currently using mock data):
1. Register for NASA API access
2. Update API endpoints in `NasaApiService`
3. Implement proper authentication

## 📊 Data Sources

SkyLens integrates with multiple NASA data sources:
- **NASA POWER API**: Climate and solar data
- **NASA GES DISC**: Global climate datasets
- **NASA Giovanni**: Multi-variable datasets
- **NASA Worldview**: Imagery and data layers

## 🎯 Target Users

- **Outdoor Enthusiasts**: Hikers, campers, anglers planning trips
- **Event Planners**: Weddings, festivals, marathons
- **Travelers & Tourists**: Trip planning based on comfort levels
- **Researchers & Students**: Climate and weather probability studies

## 🔮 Future Enhancements

### Phase 2 (3-6 months)
- Real NASA API integration
- Advanced map visualization
- Performance optimization
- Enhanced charting capabilities

### Phase 3 (6-12 months)
- AI-powered weather advisories
- Alert system for weather extremes
- Custom threshold definitions
- Multi-language support
- Offline data caching

## 📈 Success Metrics

- ⚡ <2s response time for cached queries
- 📊 90% accuracy alignment with historical NASA data
- ⏱ Average session >3 minutes
- 💾 60%+ of users export data
- ⭐ 90%+ user satisfaction

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests if applicable
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🙏 Acknowledgments

- NASA for providing comprehensive Earth observation data
- Google for Android development tools and Material Design
- The open-source community for various libraries and tools

## 📞 Support

For support, questions, or feature requests, please open an issue on GitHub.

---

**SkyLens** - Bridging the gap between short-term forecasts and long-term weather intelligence, powered by NASA's unmatched Earth data.
