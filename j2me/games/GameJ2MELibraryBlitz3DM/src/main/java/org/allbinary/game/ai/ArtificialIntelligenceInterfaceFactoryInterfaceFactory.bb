; jpackage org.allbinary.game.ai
; jclass ArtificialIntelligenceInterfaceFactoryInterfaceFactory extends Object
; jfield ArtificialIntelligenceInterfaceFactoryInterfaceFactory list
Global ArtificialIntelligenceInterfaceFactoryInterfaceFactory__sinit% = 0
Global ArtificialIntelligenceInterfaceFactoryInterfaceFactory__sv_SINGLETON% = 0
Function ArtificialIntelligenceInterfaceFactoryInterfaceFactory__sget_SINGLETON%()
    ArtificialIntelligenceInterfaceFactoryInterfaceFactory__clinit()
    Return ArtificialIntelligenceInterfaceFactoryInterfaceFactory__sv_SINGLETON
    Return 0
End Function
Function ArtificialIntelligenceInterfaceFactoryInterfaceFactory__sset_SINGLETON%(v%)
    ArtificialIntelligenceInterfaceFactoryInterfaceFactory__clinit()
    ArtificialIntelligenceInterfaceFactoryInterfaceFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function ArtificialIntelligenceInterfaceFactoryInterfaceFactory__clinit%()
    If (ArtificialIntelligenceInterfaceFactoryInterfaceFactory__sinit <> 0) Then
        Return 0
    EndIf
    ArtificialIntelligenceInterfaceFactoryInterfaceFactory__sinit = 1
    Object__clinit()
    ArtificialIntelligenceInterfaceFactoryInterfaceFactory__sv_SINGLETON = ArtificialIntelligenceInterfaceFactoryInterfaceFactory__new_0()
    Return 0
    Return 0
End Function
Function ArtificialIntelligenceInterfaceFactoryInterfaceFactory__initFields%(this%)
    ArtificialIntelligenceInterfaceFactoryInterfaceFactory__uset_list(this, jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ArtificialIntelligenceInterfaceFactoryInterfaceFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ArtificialIntelligenceInterfaceFactoryInterfaceFactory__initFields(this)
    Return 0
End Function
Function ArtificialIntelligenceInterfaceFactoryInterfaceFactory__new_0%()
    Local this%
    ArtificialIntelligenceInterfaceFactoryInterfaceFactory__clinit()
    this = jnew(jcid_ArtificialIntelligenceInterfaceFactoryInterfaceFactory, jsize_ArtificialIntelligenceInterfaceFactoryInterfaceFactory)
    ArtificialIntelligenceInterfaceFactoryInterfaceFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ArtificialIntelligenceInterfaceFactoryInterfaceFactory__m_clear_0%(this%)
    ArtificialIntelligenceInterfaceFactoryInterfaceFactory__uset_list(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ArtificialIntelligenceInterfaceFactoryInterfaceFactory__s_getInstance_0%()
    ArtificialIntelligenceInterfaceFactoryInterfaceFactory__clinit()
    Return ArtificialIntelligenceInterfaceFactoryInterfaceFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function ArtificialIntelligenceInterfaceFactoryInterfaceFactory__m_getInstanceFromCollection_1__pO%(this%, p_hashtable%)
    Local l_hashtable%, l_typeInteger%, l_type%, l_artificialIntelligenceInterfaceFactoryInterface%
    l_hashtable = p_hashtable
    l_typeInteger = jm_get_1__hO__xAny(l_hashtable, BasicAI__sget_ID())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_type = jm_intValue_0(l_typeInteger)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_artificialIntelligenceInterfaceFactoryInterface = jr_aget(jgetf_objectArray(ArtificialIntelligenceInterfaceFactoryInterfaceFactory__uget_list(this)), (l_type - 1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_artificialIntelligenceInterfaceFactoryInterface
    Return 0
    Return 0
End Function
Function ArtificialIntelligenceInterfaceFactoryInterfaceFactory__m_add_1__pO%(this%, p_artificialIntelligenceInterfaceFactoryInterface%)
    Local l_artificialIntelligenceInterfaceFactoryInterface%
    l_artificialIntelligenceInterfaceFactoryInterface = p_artificialIntelligenceInterfaceFactoryInterface
    jm_add_1__hO__xArtificialIntelligenceInterfaceFactoryInterface(ArtificialIntelligenceInterfaceFactoryInterfaceFactory__uget_list(this), l_artificialIntelligenceInterfaceFactoryInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

