; jpackage org.allbinary.game.configuration.feature
; jclass MainFeatureFactory extends Object
; jfield MainFeatureFactory FULL_SCREEN TITLE_BAR STATIC LOAD_ONDEMAND LOAD_ALL
Global MainFeatureFactory__sinit% = 0
Global MainFeatureFactory__sv_instance% = 0
Function MainFeatureFactory__sget_instance%()
    MainFeatureFactory__clinit()
    Return MainFeatureFactory__sv_instance
    Return 0
End Function
Function MainFeatureFactory__sset_instance%(v%)
    MainFeatureFactory__clinit()
    MainFeatureFactory__sv_instance = v
    Return v
    Return 0
End Function
Function MainFeatureFactory__clinit%()
    If (MainFeatureFactory__sinit <> 0) Then
        Return 0
    EndIf
    MainFeatureFactory__sinit = 1
    Object__clinit()
    MainFeatureFactory__sv_instance = MainFeatureFactory__new_0()
    Return 0
    Return 0
End Function
Function MainFeatureFactory__initFields%(this%)
    MainFeatureFactory__uset_FULL_SCREEN(this, Feature__new_1(jr_str(jls_8a8e57b1911b99b9)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MainFeatureFactory__uset_TITLE_BAR(this, Feature__new_1(jr_str(jls_3d3d0373dd51c7b5)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MainFeatureFactory__uset_STATIC(this, Feature__new_1(jr_str(jls_9660b3fe4923d269)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MainFeatureFactory__uset_LOAD_ONDEMAND(this, Feature__new_1(jr_str(jls_059a8db9ae78e72e)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    MainFeatureFactory__uset_LOAD_ALL(this, Feature__new_1(jr_str(jls_e256a1015790e22d)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function MainFeatureFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return MainFeatureFactory__initFields(this)
    Return 0
End Function
Function MainFeatureFactory__new_0%()
    Local this%
    MainFeatureFactory__clinit()
    this = jnew(jcid_MainFeatureFactory, jsize_MainFeatureFactory)
    MainFeatureFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function MainFeatureFactory__s_getInstance_0%()
    MainFeatureFactory__clinit()
    Return MainFeatureFactory__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_059a8db9ae78e72e "Load OnDemand"
; jstr jls_3d3d0373dd51c7b5 "Title Bar"
; jstr jls_8a8e57b1911b99b9 "Full Screen"
; jstr jls_9660b3fe4923d269 "Static Dependent Feature"
; jstr jls_e256a1015790e22d "Load All"

