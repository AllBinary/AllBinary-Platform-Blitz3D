; jpackage org.allbinary.media.graphics.geography.map.racetrack
; jclass RaceTrackGameFeature extends GameFeature
Global RaceTrackGameFeature__sinit% = 0
Global RaceTrackGameFeature__sv_MINI_MAP% = 0
Function RaceTrackGameFeature__sget_MINI_MAP%()
    RaceTrackGameFeature__clinit()
    Return RaceTrackGameFeature__sv_MINI_MAP
    Return 0
End Function
Function RaceTrackGameFeature__sset_MINI_MAP%(v%)
    RaceTrackGameFeature__clinit()
    RaceTrackGameFeature__sv_MINI_MAP = v
    Return v
    Return 0
End Function
Global RaceTrackGameFeature__sv_AUTO_FINISH_AI% = 0
Function RaceTrackGameFeature__sget_AUTO_FINISH_AI%()
    RaceTrackGameFeature__clinit()
    Return RaceTrackGameFeature__sv_AUTO_FINISH_AI
    Return 0
End Function
Function RaceTrackGameFeature__sset_AUTO_FINISH_AI%(v%)
    RaceTrackGameFeature__clinit()
    RaceTrackGameFeature__sv_AUTO_FINISH_AI = v
    Return v
    Return 0
End Function
Function RaceTrackGameFeature__clinit%()
    If (RaceTrackGameFeature__sinit <> 0) Then
        Return 0
    EndIf
    RaceTrackGameFeature__sinit = 1
    GameFeature__clinit()
    RaceTrackGameFeature__sv_MINI_MAP = RaceTrackGameFeature__new_1(jr_str(jls_7b15d5004a327622))
    RaceTrackGameFeature__sv_AUTO_FINISH_AI = RaceTrackGameFeature__new_1(jr_str(jls_3f014415b3f0d2e5))
    Return 0
    Return 0
End Function
Function RaceTrackGameFeature__initFields%(this%)
    Return 0
    Return 0
End Function
Function RaceTrackGameFeature__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    GameFeature__init_1(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RaceTrackGameFeature__initFields(this)
    Return 0
    Return 0
End Function
Function RaceTrackGameFeature__new_1%(p_name%)
    Local this%
    RaceTrackGameFeature__clinit()
    this = jnew(jcid_RaceTrackGameFeature, jsize_RaceTrackGameFeature)
    RaceTrackGameFeature__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_3f014415b3f0d2e5 "Auto Finish AI"
; jstr jls_7b15d5004a327622 "Mini Map"

