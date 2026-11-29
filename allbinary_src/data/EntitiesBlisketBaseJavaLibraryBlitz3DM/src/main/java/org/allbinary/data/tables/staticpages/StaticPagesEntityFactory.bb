; jpackage org.allbinary.data.tables.staticpages
; jclass StaticPagesEntityFactory extends Object
; jfield StaticPagesEntityFactory logUtil
Global StaticPagesEntityFactory__sinit% = 0
Global StaticPagesEntityFactory__sv_instance% = 0
Function StaticPagesEntityFactory__sget_instance%()
    StaticPagesEntityFactory__clinit()
    Return StaticPagesEntityFactory__sv_instance
    Return 0
End Function
Function StaticPagesEntityFactory__sset_instance%(v%)
    StaticPagesEntityFactory__clinit()
    StaticPagesEntityFactory__sv_instance = v
    Return v
    Return 0
End Function
Function StaticPagesEntityFactory__clinit%()
    If (StaticPagesEntityFactory__sinit <> 0) Then
        Return 0
    EndIf
    StaticPagesEntityFactory__sinit = 1
    Object__clinit()
    StaticPagesEntityFactory__sv_instance = StaticPagesEntityFactory__new_0()
    Return 0
    Return 0
End Function
Function StaticPagesEntityFactory__initFields%(this%)
    StaticPagesEntityFactory__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StaticPagesEntityFactory__s_getInstance_0%()
    StaticPagesEntityFactory__clinit()
    Return StaticPagesEntityFactory__sget_instance()
    Return 0
    Return 0
End Function
Function StaticPagesEntityFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StaticPagesEntityFactory__initFields(this)
    Return 0
    Return 0
End Function
Function StaticPagesEntityFactory__new_0%()
    Local this%
    StaticPagesEntityFactory__clinit()
    this = jnew(jcid_StaticPagesEntityFactory, jsize_StaticPagesEntityFactory)
    StaticPagesEntityFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StaticPagesEntityFactory__m_getStaticPagesEntityInstance_0%(this%)
    Local jt_0%, l_e%, l_commonStrings%
    Repeat
        Return StaticPagesEntity__new_0()
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_ENTITYFACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(StaticPagesEntityFactory__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jgetf_GET_INSTANCE(l_commonStrings), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

