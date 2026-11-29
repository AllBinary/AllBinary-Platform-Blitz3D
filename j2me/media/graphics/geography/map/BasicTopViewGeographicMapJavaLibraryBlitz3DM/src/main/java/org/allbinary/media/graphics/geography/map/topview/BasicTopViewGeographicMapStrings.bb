; jpackage org.allbinary.media.graphics.geography.map.topview
; jclass BasicTopViewGeographicMapStrings extends Object
; jfield BasicTopViewGeographicMapStrings DEFAULT OTHER WALL OFF_MAP FLOOR DOOR STAIRS_UP STAIRS_DOWN
Global BasicTopViewGeographicMapStrings__sinit% = 0
Global BasicTopViewGeographicMapStrings__sv_instance% = 0
Function BasicTopViewGeographicMapStrings__sget_instance%()
    BasicTopViewGeographicMapStrings__clinit()
    Return BasicTopViewGeographicMapStrings__sv_instance
    Return 0
End Function
Function BasicTopViewGeographicMapStrings__sset_instance%(v%)
    BasicTopViewGeographicMapStrings__clinit()
    BasicTopViewGeographicMapStrings__sv_instance = v
    Return v
    Return 0
End Function
Function BasicTopViewGeographicMapStrings__clinit%()
    If (BasicTopViewGeographicMapStrings__sinit <> 0) Then
        Return 0
    EndIf
    BasicTopViewGeographicMapStrings__sinit = 1
    Object__clinit()
    BasicTopViewGeographicMapStrings__sv_instance = BasicTopViewGeographicMapStrings__new_0()
    Return 0
    Return 0
End Function
Function BasicTopViewGeographicMapStrings__initFields%(this%)
    BasicTopViewGeographicMapStrings__uset_DEFAULT(this, jr_str(jls_7a1920d61156abc0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTopViewGeographicMapStrings__uset_OTHER(this, jr_str(jls_6311ae17c1ee52b3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTopViewGeographicMapStrings__uset_WALL(this, jr_str(jls_94e8a499539d1a47))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTopViewGeographicMapStrings__uset_OFF_MAP(this, jr_str(jls_4c71045b8a01125a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTopViewGeographicMapStrings__uset_FLOOR(this, jr_str(jls_f3f6d0343d56ce88))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTopViewGeographicMapStrings__uset_DOOR(this, jr_str(jls_f44e14d49cd011d1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTopViewGeographicMapStrings__uset_STAIRS_UP(this, jr_str(jls_1487e1f1d873a9bd))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicTopViewGeographicMapStrings__uset_STAIRS_DOWN(this, jr_str(jls_adad58c7dcec2867))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicTopViewGeographicMapStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicTopViewGeographicMapStrings__initFields(this)
    Return 0
End Function
Function BasicTopViewGeographicMapStrings__new_0%()
    Local this%
    BasicTopViewGeographicMapStrings__clinit()
    this = jnew(jcid_BasicTopViewGeographicMapStrings, jsize_BasicTopViewGeographicMapStrings)
    BasicTopViewGeographicMapStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicTopViewGeographicMapStrings__s_getInstance_0%()
    BasicTopViewGeographicMapStrings__clinit()
    Return BasicTopViewGeographicMapStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_1487e1f1d873a9bd "StairsUp"
; jstr jls_4c71045b8a01125a "OffMap"
; jstr jls_6311ae17c1ee52b3 "Other"
; jstr jls_7a1920d61156abc0 "Default"
; jstr jls_94e8a499539d1a47 "Wall"
; jstr jls_adad58c7dcec2867 "StairsDown"
; jstr jls_f3f6d0343d56ce88 "Floor"
; jstr jls_f44e14d49cd011d1 "Door"

