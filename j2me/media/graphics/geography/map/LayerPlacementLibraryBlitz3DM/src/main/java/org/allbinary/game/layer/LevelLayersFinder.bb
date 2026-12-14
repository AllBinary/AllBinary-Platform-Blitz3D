; jpackage org.allbinary.game.layer
; jclass LevelLayersFinder extends Object
; jfield LevelLayersFinder enumerationUtil
Global LevelLayersFinder__sinit% = 0
Global LevelLayersFinder__sv_instance% = 0
Function LevelLayersFinder__sget_instance%()
    LevelLayersFinder__clinit()
    Return LevelLayersFinder__sv_instance
    Return 0
End Function
Function LevelLayersFinder__sset_instance%(v%)
    LevelLayersFinder__clinit()
    LevelLayersFinder__sv_instance = v
    Return v
    Return 0
End Function
Function LevelLayersFinder__clinit%()
    If (LevelLayersFinder__sinit <> 0) Then
        Return 0
    EndIf
    LevelLayersFinder__sinit = 1
    Object__clinit()
    LevelLayersFinder__sv_instance = LevelLayersFinder__new_0()
    Return 0
    Return 0
End Function
Function LevelLayersFinder__initFields%(this%)
    LevelLayersFinder__uset_enumerationUtil(this, EnumerationUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LevelLayersFinder__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LevelLayersFinder__initFields(this)
    Return 0
End Function
Function LevelLayersFinder__new_0%()
    Local this%
    LevelLayersFinder__clinit()
    this = jnew(jcid_LevelLayersFinder, jsize_LevelLayersFinder)
    LevelLayersFinder__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LevelLayersFinder__s_getInstance_0%()
    LevelLayersFinder__clinit()
    Return LevelLayersFinder__sget_instance()
    Return 0
    Return 0
End Function
Function LevelLayersFinder__m_get_1__pO%(this%, p_hashtable%)
    Local l_hashtable%, l_smallIntegerSingletonFactory%, l_list%, l_enumeration%, l_layerHashtableCanBeNull%
    Local l_integerCanBeNull%, l_cachedIntegerCanBeNull%
    l_hashtable = p_hashtable
    l_smallIntegerSingletonFactory = SmallIntegerSingletonFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_list = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_enumeration = jm_keys_0(l_hashtable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_layerHashtableCanBeNull = 0
    l_integerCanBeNull = 0
    l_cachedIntegerCanBeNull = 0
    While (jm_hasMoreElements_1__hO__xEnumeration(LevelLayersFinder__uget_enumerationUtil(this), l_enumeration) <> 0)
        l_layerHashtableCanBeNull = jm_get_1__hO__xAny(l_hashtable, jm_nextElement_1__hO__xEnumeration(LevelLayersFinder__uget_enumerationUtil(this), l_enumeration))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_integerCanBeNull = jm_get_1__hO__xAny(l_layerHashtableCanBeNull, Layer__sget_ID())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_cachedIntegerCanBeNull = jm_getAt_1__hI(l_smallIntegerSingletonFactory, jm_intValue_0(l_integerCanBeNull))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hO__xInteger(l_list, l_cachedIntegerCanBeNull) = 0) Then
            jm_add_1__hO__xInteger(l_list, l_cachedIntegerCanBeNull)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_list
    Return 0
    Return 0
End Function

