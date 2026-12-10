import utilities.API_Functions

// NOTE: Run this test manually. It is not in API-Federation_Regression because it is very heavy.
// /file/by/description/count returns one entry per distinct description (about 1.2 million values,
// roughly 97 MB of JSON from KidsFirst alone, in about 84 seconds) and sometimes a 502. The response
// bodies are printed and logged several times per run, which can slow Katalon Studio a lot. Prefer console mode.

API_Functions.verifyFederationNodesVersusAggLayerCounts(
	'Files-Description',
	'AL_FileCounts_by_Description'
)