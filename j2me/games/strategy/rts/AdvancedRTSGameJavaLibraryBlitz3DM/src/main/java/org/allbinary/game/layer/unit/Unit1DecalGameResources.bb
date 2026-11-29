; jpackage org.allbinary.game.layer.unit
; jclass Unit1DecalGameResources extends BasicGameResources
Global Unit1DecalGameResources__sinit% = 0
Global Unit1DecalGameResources__sv_instance% = 0
Function Unit1DecalGameResources__sget_instance%()
    Unit1DecalGameResources__clinit()
    Return Unit1DecalGameResources__sv_instance
    Return 0
End Function
Function Unit1DecalGameResources__sset_instance%(v%)
    Unit1DecalGameResources__clinit()
    Unit1DecalGameResources__sv_instance = v
    Return v
    Return 0
End Function
Function Unit1DecalGameResources__clinit%()
    If (Unit1DecalGameResources__sinit <> 0) Then
        Return 0
    EndIf
    Unit1DecalGameResources__sinit = 1
    BasicGameResources__clinit()
    Unit1DecalGameResources__sv_instance = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function Unit1DecalGameResources__initFields%(this%)
    Return 0
    Return 0
End Function
Function Unit1DecalGameResources__s_getInstance_0%()
    Unit1DecalGameResources__clinit()
    If (Unit1DecalGameResources__sget_instance() = jgetf_NULL_OBJECT(NullUtil__s_getInstance_0())) Then
        Unit1DecalGameResources__sset_instance(Unit1DecalGameResources__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return Unit1DecalGameResources__sget_instance()
    Return 0
    Return 0
End Function
Function Unit1DecalGameResources__init_0%(this%)
    Local l_ROOT%, l_SMALL%, l_MEDIUM%, l_SIZE_FOUR%, l_SIZE_FIVE%, l_SIZE_SIX%, jt_0%, l_SIZE%
    BasicGameResources__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Unit1DecalGameResources__initFields(this)
    l_ROOT = jr_str(jls_cb591966e11a5baf)
    l_SMALL = jr_str(jls_78d853c7a5d73d7d)
    l_MEDIUM = l_SMALL
    l_SIZE_FOUR = l_SMALL
    l_SIZE_FIVE = l_SMALL
    l_SIZE_SIX = l_SMALL
    jt_0 = jr_newArray(5)
    jr_aput(jt_0, 0, l_SMALL)
    jr_aput(jt_0, 1, l_MEDIUM)
    jr_aput(jt_0, 2, l_SIZE_FOUR)
    jr_aput(jt_0, 3, l_SIZE_FIVE)
    jr_aput(jt_0, 4, l_SIZE_SIX)
    l_SIZE = jt_0
    BasicGameResources__m_init_2__hSA(this, l_ROOT, l_SIZE)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Unit1DecalGameResources__new_0%()
    Local this%
    Unit1DecalGameResources__clinit()
    this = jnew(jcid_Unit1DecalGameResources, jsize_Unit1DecalGameResources)
    Unit1DecalGameResources__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Unit1DecalGameResources__m_append_2__pSS%(this%, p_ROOT%, p_sizeString%)
    Local l_ROOT%, l_sizeString%
    l_ROOT = p_ROOT
    l_sizeString = p_sizeString
    BasicGameResources__m_append_2__hSS(this, l_ROOT, l_sizeString)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Unit1DecalGameResources__m_getString_0%(this%)
    If (AndroidUtil__s_isAndroid_0() <> 0) Then
        Return jm_getStringForFeature_1__hU(GameGraphicsResourceUtil__s_getInstance_0(), jgetf_SPRITE_QUARTER_ROTATION_GRAPHICS(GraphicsFeatureFactory__s_getInstance_0()))
    Else
        Return BasicGameResources__m_getString_0(this)
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_78d853c7a5d73d7d "_20_by_20.png"
; jstr jls_cb591966e11a5baf "/unit_decal"

