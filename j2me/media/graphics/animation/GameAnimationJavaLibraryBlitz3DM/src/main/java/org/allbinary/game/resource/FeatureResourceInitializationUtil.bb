; jpackage org.allbinary.game.resource
; jclass FeatureResourceInitializationUtil extends Object
; jfield FeatureResourceInitializationUtil logUtil
Global FeatureResourceInitializationUtil__sinit% = 0
Global FeatureResourceInitializationUtil__sv_instance% = 0
Function FeatureResourceInitializationUtil__sget_instance%()
    FeatureResourceInitializationUtil__clinit()
    Return FeatureResourceInitializationUtil__sv_instance
    Return 0
End Function
Function FeatureResourceInitializationUtil__sset_instance%(v%)
    FeatureResourceInitializationUtil__clinit()
    FeatureResourceInitializationUtil__sv_instance = v
    Return v
    Return 0
End Function
Function FeatureResourceInitializationUtil__clinit%()
    If (FeatureResourceInitializationUtil__sinit <> 0) Then
        Return 0
    EndIf
    FeatureResourceInitializationUtil__sinit = 1
    Object__clinit()
    FeatureResourceInitializationUtil__sv_instance = FeatureResourceInitializationUtil__new_0()
    Return 0
    Return 0
End Function
Function FeatureResourceInitializationUtil__initFields%(this%)
    FeatureResourceInitializationUtil__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function FeatureResourceInitializationUtil__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return FeatureResourceInitializationUtil__initFields(this)
    Return 0
End Function
Function FeatureResourceInitializationUtil__new_0%()
    Local this%
    FeatureResourceInitializationUtil__clinit()
    this = jnew(jcid_FeatureResourceInitializationUtil, jsize_FeatureResourceInitializationUtil)
    FeatureResourceInitializationUtil__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function FeatureResourceInitializationUtil__s_getInstance_0%()
    FeatureResourceInitializationUtil__clinit()
    Return FeatureResourceInitializationUtil__sget_instance()
    Return 0
    Return 0
End Function
Function FeatureResourceInitializationUtil__m_init_1__pI%(this%, p_level%)
    Local l_level%, l_commonStrings%, l_featuredResourceFactory%
    l_level = p_level
    l_commonStrings = CommonStrings__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(FeatureResourceInitializationUtil__uget_logUtil(this), jgetf_START(l_commonStrings), this, jgetf_INIT(l_commonStrings))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_featuredResourceFactory = FeaturedAnimationInterfaceFactoryInterfaceFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_1__hI(l_featuredResourceFactory, l_level)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_1__hI(FeaturedResourceRelativeRelationshipFactory__s_getInstance_0(), l_level)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

