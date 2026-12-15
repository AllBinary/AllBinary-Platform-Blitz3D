; jpackage org.allbinary.game.ai
; jclass BasicAI extends ArtificialIntelligence implements GameKeyEventSourceInterface
; jfield BasicAI logUtil commonStrings gameKeyEventFactory ownerLayerInterface gameInput lastKey
Global BasicAI__sinit% = 0
Global BasicAI__sv_AI_VISITOR% = 0
Function BasicAI__sget_AI_VISITOR%()
    BasicAI__clinit()
    Return BasicAI__sv_AI_VISITOR
    Return 0
End Function
Function BasicAI__sset_AI_VISITOR%(v%)
    BasicAI__clinit()
    BasicAI__sv_AI_VISITOR = v
    Return v
    Return 0
End Function
Global BasicAI__sv_ID% = 0
Function BasicAI__sget_ID%()
    BasicAI__clinit()
    Return BasicAI__sv_ID
    Return 0
End Function
Function BasicAI__sset_ID%(v%)
    BasicAI__clinit()
    BasicAI__sv_ID = v
    Return v
    Return 0
End Function
Function BasicAI__clinit%()
    If (BasicAI__sinit <> 0) Then
        Return 0
    EndIf
    BasicAI__sinit = 1
    ArtificialIntelligence__clinit()
    BasicAI__sv_AI_VISITOR = jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 2)
    BasicAI__sv_ID = jm_getAt_1__hI(SmallIntegerSingletonFactory__s_getInstance_0(), 1)
    Return 0
    Return 0
End Function
Function BasicAI__initFields%(this%)
    BasicAI__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicAI__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicAI__uset_gameKeyEventFactory(this, GameKeyEventFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicAI__uset_lastKey(this, ($FFFFFFFF))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicAI__init_2%(this%, p_ownerLayerInterface%, p_gameInput%)
    Local l_ownerLayerInterface%, l_gameInput%
    l_ownerLayerInterface = p_ownerLayerInterface
    l_gameInput = p_gameInput
    ArtificialIntelligence__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicAI__initFields(this)
    BasicAI__uset_ownerLayerInterface(this, l_ownerLayerInterface)
    BasicAI__uset_gameInput(this, l_gameInput)
    Return 0
    Return 0
End Function
Function BasicAI__new_2%(p_ownerLayerInterface%, p_gameInput%)
    Local this%
    BasicAI__clinit()
    this = jnew(jcid_BasicAI, jsize_BasicAI)
    BasicAI__init_2(this, p_ownerLayerInterface, p_gameInput)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicAI__m_processAI_1__pO__xAllBinaryLayerManager%(this%, p_allBinaryLayerManager%)
    Local l_allBinaryLayerManager%
    l_allBinaryLayerManager = p_allBinaryLayerManager
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(BasicAI__uget_commonStrings(this))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicAI__m_processKeyAI_1__pI%(this%, p_key%)
    Local l_key%
    l_key = p_key
    If (l_key <> ($FFFFFFFF)) Then
        jm_add_1__hU(BasicAI__uget_gameInput(this), jm_getInstanceForKey_2__hOI(BasicAI__uget_gameKeyEventFactory(this), this, l_key))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function BasicAI__m_setLastKey_1__pI%(this%, p_lastKey%)
    Local l_lastKey%
    l_lastKey = p_lastKey
    BasicAI__uset_lastKey(this, l_lastKey)
    Return 0
    Return 0
End Function
Function BasicAI__m_getLastKey_0%(this%)
    Return BasicAI__uget_lastKey(this)
    Return 0
    Return 0
End Function
Function BasicAI__m_getOwnerLayerInterface_0%(this%)
    Return BasicAI__uget_ownerLayerInterface(this)
    Return 0
    Return 0
End Function
Function BasicAI__m_getGameInput_0%(this%)
    Return BasicAI__uget_gameInput(this)
    Return 0
    Return 0
End Function
Function BasicAI__m_getName_0%(this%)
    Return jm_getName_0(jr_classOfObject(this))
    Return 0
    Return 0
End Function
Function BasicAI__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jgetf_NEW_LINE(CommonSeps__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_getName_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_d7dab44f7fa3ef0e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hU(l_stringBuffer, CanvasUtil__s_getKeyName_1__hI(jm_getLastKey_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
Function BasicAI__m_getSourceId_0%(this%)
    Return 1
    Return 0
    Return 0
End Function
; jstr jls_d7dab44f7fa3ef0e " LastKey: "

