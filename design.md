This document details how our racing game should work. 

# Setup:
- Choose a name (between 3 to 15 characters)
- Select season length which determines the number of races (between 5 and 15)
- Purchase between 1 and 3 cars

# Car:
A car should have all of the following stats:

- Average/top speed (in km/h)
- Handling (numerical value, higher is better)
- Reliability (A percentage value indicating how likely it is the car *won't* break down).
- Fuel economy (how many km the car can travel before needing a refuel)
- Cost (in dollars, integer value)
- Upgrades (A list of tuning parts installed on the car)
- Name (string)
- Description (1-2 sentences)

# Difficulty:
- Easy (perhaps called Novice)
- Medium (perhaps called Professional)
- Hard (perhaps called Expert)
## Effects of difficulty:
- Opponent 'skill' should increase with difficulty
- Chances of breaking down should increase with difficulty
- Starting money should decrease with difficulty
- Sell percentage decreases with difficulty
- Price of cars and tuning parts should increase with difficulty
- Prize money for finishing well (top 50%) should increase with difficulty
- Prize money for finishing poorly (bottom 50%) should decrease with difficulty

# Races:
- There should be at least 3 races to choose from
- Playing on a harder difficulty should unlock more races
- Each race must have at least one route
- Playing on a harder difficulty may unlock more routes
## The player must be able to see the following:
- Duration of the race in hours (game time passes much faster than real time, perhaps each second in real life = 1 minute in-game)
- The routes available to choose
- Entries (how many other cars will be competing)
- Prize money (A breakdown of what each position will earn the player)

# Routes:
- Description (1 to 2 sentences detailing its properties)
- Total distance in km
- How many fuel stops there are
- Difficulty (on a scale from 1 to 5 or 1 to 10)
Routes should affect the car stats based on its properties. Windy routes will affect the speed and fuel economy, dirt and snow routes affect handling and reliability, etc.
For example, a mountainous route could be beneficial for a car with 4WD, but a straight route would be better for a car with a high top speed.

# Racing:
- Average duration of race in real time should be around 3 minutes.
- When the player approaches a fuel station, they should be given a chance to refill. A dialog should pop up about 10 - 15 seconds before reaching the station. Refueling should take between 10-20 minutes in-game depending on the fuel economy (subject to change,
the player should feel like they are losing time, but it shouldn't take so long the player gets bored)
- If the player runs out of fuel, they are forced to retire from the race and will earn no prize money.
- One or more random events may occur during the race.
- The race ends when the duration of the race expires or when all cars cross the finish line. Alternatively, the player may exit the race after they finish.
- After the race, the player should be able to see their standings and the amount of prize money won, or alternatively, the reason they didn't finish the race.

# Random Events:
- The player's car breaks down. The player can retire or pay money for repairs. (They could potentially be towed to a service station, which means routes would have to have service stations too)
- You stop to pick up a stranded traveler. You lose a few minutes in-game but earn some prize money in exchange
- Severe weather blocks a route. An environment-specific announcement could be made, e.g. Mountain route closed due to rockfall, beach route closed due to high tides/flooding, etc.

# Game over conditions:
- The player has competed in all races
- The player does not have a functional car and has insufficient funds to repair it or buy a new one.
# Game over screen:
## This screen must display:
- The player's name
- The season length
- Number of races successfully completed (not necessarily equal to season length if player retired early, see above)
- The player's average placing over all completed races (what to do in case of DNF?)
- Total prize money won

# Tuning parts
- Tuning parts are bought and sold from the shop
- They should have names like 'Racing brakes', 'Nitro', 'Racing tyres', 'Racing suspension', 'Improved fuel tank', etc.
- In addition, they should have a 1-2 sentence description
- You can buy as many tuning parts as you like, but you cannot apply two of the same tuning part onto one car.
- Before selling a tuning part, it must be removed from the car if applicable. (Decide whether this should be done automatically)
- The performance improvement will provide either an additive or multiplicative bonus, but each stat will be capped at an arbitrary limit for each car, so the improvement may diminish. This is to encourage players to round out the stats more and also not rely entirely on tuning parts.

# Shop
- Both cars and tuning parts can be bought and sold at the shop
- Sellback price should be around 60% of the buying price for medium/Professional difficulty, 70% for easy difficulty, and 50% for hard difficulty.
- However, selling the car for scrap results in a sellback price of 10% for all difficulties.
- Functional cars can technically be sold for scrap, but broken down cars can only be sold for scrap

# Race simulation (UI)
## This concerns how the race will be simulated internally and how it may be displayed
- The race distance will be measured in metres. If the race has multiple routes, then each car will travel the length of the route
- Every 'tick', the cars will all move forward a certain distance
- The distance travelled will primarily be affected by the car's average speed, then the car's handling (depending on the route's terrain), and finally the fuel economy (cars with high fuel economy will travel a little slower and vice versa). There may be an element of randomness to even the playing field
- Each route will have periodic 'corners'. When a car encounters a corner, it will have to slow down, and then speed up again. How much it slows down is solely dependent on the car's handling. The density of the corners will depend on the type of the route
- In the UI, each route could be represented by a line to show how long it is. This section will be referred to as the track view
- Each car should be represented by a symbol in the track view
- There should also be a more detailed section showing the cars ordered by position, with an icon showing what the car looks like as well as its name.
- Each car's position should be determined by what *percentage* of the route has been completed. e.g. If one car has completed 7km of its 10km route, and another car has completed 8km of its 12km route, then the first car is ahead.
- Fuel stops should be regularly spaced, every 4-6 km or so (subject to change). There may be a small section of the UI dedicated to showing the distance to the next fuel stop, along with how much further the car can go until running out of fuel
- In the case of a fuel stop or stranded traveller, the player should be notified when they are 1km away, i.e. show pop-up when player gets close enough
- AI cars shouldn't run out of fuel (it would make the race less exciting), but they should stop occasionally to be fair to the player
- The chance of an AI car breaking down randomly should be low, but in the case of the severe weather event, it should affect AI cars equally.
- If AI cars are too far ahead or too behind, they should slightly [rubberband](https://en.wikipedia.org/wiki/Dynamic_game_difficulty_balancing#Approaches) towards the player's position to make the race appear closer
