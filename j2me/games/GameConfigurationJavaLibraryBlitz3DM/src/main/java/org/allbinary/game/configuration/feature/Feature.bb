; jpackage org.allbinary.game.configuration.feature
; jclass Feature extends Object
; jfield Feature name
Global Feature__sinit% = 0
Global Feature__sv_hashtable% = 0
Function Feature__sget_hashtable%()
    Feature__clinit()
    Return Feature__sv_hashtable
    Return 0
End Function
Function Feature__sset_hashtable%(v%)
    Feature__clinit()
    Feature__sv_hashtable = v
    Return v
    Return 0
End Function
Function Feature__clinit%()
    If (Feature__sinit <> 0) Then
        Return 0
    EndIf
    Feature__sinit = 1
    Object__clinit()
    Feature__sv_hashtable = jm_createHashtable_0(StdUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function Feature__initFields%(this%)
    Return 0
    Return 0
End Function
Function Feature__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Feature__initFields(this)
    Feature__uset_name(this, l_name)
    Feature__s_add_2__hSO(l_name, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(ChangedGameFeatureListener__s_getInstance_0(), this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Feature__new_1%(p_name%)
    Local this%
    Feature__clinit()
    this = jnew(jcid_Feature, jsize_Feature)
    Feature__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Feature__s_getInstance_1__pS%(p_name%)
    Local l_name%
    Feature__clinit()
    l_name = p_name
    Return jm_get_1__hS(Feature__sget_hashtable(), l_name)
    Return 0
    Return 0
End Function
Function Feature__s_add_2__pSO%(p_name%, p_gameFeature%)
    Local l_name%, l_gameFeature%
    Feature__clinit()
    l_name = p_name
    l_gameFeature = p_gameFeature
    jm_put_2__hSO__xString_Feature(Feature__sget_hashtable(), l_name, l_gameFeature)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Feature__m_toString_0%(this%)
    Return jm_getName_0(this)
    Return 0
    Return 0
End Function
Function Feature__m_getName_0%(this%)
    Return Feature__uget_name(this)
    Return 0
    Return 0
End Function

