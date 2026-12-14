; jpackage org.allbinary.game.combat.destroy.event
; jclass DestroyedEvent extends AllBinaryEventObject
; jfield DestroyedEvent allBinaryGameCanvas allBinaryLayerInterface
Global DestroyedEvent__sinit% = 0
Function DestroyedEvent__clinit%()
    If (DestroyedEvent__sinit <> 0) Then
        Return 0
    EndIf
    DestroyedEvent__sinit = 1
    AllBinaryEventObject__clinit()
    Return 0
    Return 0
End Function
Function DestroyedEvent__initFields%(this%)
    DestroyedEvent__uset_allBinaryGameCanvas(this, NullGameCanvas__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DestroyedEvent__uset_allBinaryLayerInterface(this, AllBinaryLayer__sget_NULL_ALLBINARY_LAYER())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DestroyedEvent__init_1%(this%, p_combatGameCanvas%)
    Local l_combatGameCanvas%
    l_combatGameCanvas = p_combatGameCanvas
    AllBinaryEventObject__init_1(this, DestroyedEventHandler__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DestroyedEvent__initFields(this)
    jm_setAllBinaryGameCanvas_1__hO__xAllBinaryGameCanvas(this, l_combatGameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DestroyedEvent__new_1%(p_combatGameCanvas%)
    Local this%
    DestroyedEvent__clinit()
    this = jnew(jcid_DestroyedEvent, jsize_DestroyedEvent)
    DestroyedEvent__init_1(this, p_combatGameCanvas)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DestroyedEvent__m_getAllBinaryGameCanvas_0%(this%)
    Return DestroyedEvent__uget_allBinaryGameCanvas(this)
    Return 0
    Return 0
End Function
Function DestroyedEvent__m_getLayerInterface_0%(this%)
    Return DestroyedEvent__uget_allBinaryLayerInterface(this)
    Return 0
    Return 0
End Function
Function DestroyedEvent__m_setAllBinaryGameCanvas_1__pO%(this%, p_allBinaryGameCanvas%)
    Local l_allBinaryGameCanvas%
    l_allBinaryGameCanvas = p_allBinaryGameCanvas
    DestroyedEvent__uset_allBinaryGameCanvas(this, l_allBinaryGameCanvas)
    Return 0
    Return 0
End Function
Function DestroyedEvent__m_setLayerInterfaceForCircularStaticPool_1__pO%(this%, p_allBinaryLayerInterface%)
    Local l_allBinaryLayerInterface%
    l_allBinaryLayerInterface = p_allBinaryLayerInterface
    DestroyedEvent__uset_allBinaryLayerInterface(this, l_allBinaryLayerInterface)
    Return 0
    Return 0
End Function
Function DestroyedEvent__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_7366a4cb829da567))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_c832ad4b2bc9d3e6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_0(DestroyedEvent__uget_allBinaryLayerInterface(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jr_str(jls_dca898d18741beab))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, jm_toString_1__hO(StringUtil__s_getInstance_0(), jm_getAllBinaryGameCanvas_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_7366a4cb829da567 "DestroyedEvent: ~000A"
; jstr jls_c832ad4b2bc9d3e6 "AllBinaryLayerInterface: "
; jstr jls_dca898d18741beab "~000AAllBinaryGameCanvas: "

