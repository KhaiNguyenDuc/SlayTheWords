DROP TABLE IF EXISTS turns;
DROP TABLE IF EXISTS fights;
DROP TABLE IF EXISTS scenarios;
DROP TABLE IF EXISTS players;
DROP TABLE IF EXISTS bosses;

CREATE TABLE IF NOT EXISTS players(
	id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
	name varchar(20) NOT NULL UNIQUE,
	created_at timestamptz DEFAULT now(),
	updated_at timestamptz DEFAULT now()
);

CREATE TABLE IF NOT EXISTS bosses(
	id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
	name varchar(20) NOT NULL UNIQUE,
	level varchar(20) NOT NULL CHECK(level IN ('EASY', 'MEDIUM', 'HARD')),
	max_hp int NOT NULL CHECK(max_hp > 0),
	persona text NOT NULL,
	created_at timestamptz DEFAULT now(),
	updated_at timestamptz DEFAULT now()
);

CREATE TABLE IF NOT EXISTS scenarios(
	id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
	difficulty varchar(20) NOT NULL CHECK(difficulty IN ('EASY', 'MEDIUM', 'HARD')),
	context text NOT NULL,
	opening_question text NOT NULL,
	created_at timestamptz DEFAULT now(),
	updated_at timestamptz DEFAULT now()
);

CREATE TABLE IF NOT EXISTS fights(
	id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
	player_id uuid NOT NULL REFERENCES players(id) ON DELETE CASCADE,
	boss_id uuid  NOT NULL REFERENCES bosses(id),
	scenario_id uuid  NOT NULL REFERENCES scenarios(id),
	status varchar(20) NOT NULL,
	player_hp int NOT NULL CHECK(player_hp >= 0),
	boss_hp int NOT NULL CHECK(boss_hp >= 0),
	current_question text,
	version bigint NOT NULL DEFAULT 0,
	created_at timestamptz DEFAULT now(),
	updated_at timestamptz DEFAULT now(),
	ended_at timestamptz
);

CREATE TABLE IF NOT EXISTS turns(
	id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
	fight_id uuid NOT NULL REFERENCES fights(id) ON DELETE CASCADE,
	turn_number int NOT NULL,
	question text NOT NULL,
	player_answer text NOT NULL,
	grade varchar(20) NOT NULL CHECK(grade IN ('GREAT', 'GOOD', 'WEAK', 'MISS')),
	boss_reaction text NOT NULL,
	tip text,
	player_hp_after int,
	boss_hp_after int,
	created_at timestamptz DEFAULT now(),
	updated_at timestamptz DEFAULT now(),
	CONSTRAINT unique_fight_turn UNIQUE(fight_id, turn_number)
);