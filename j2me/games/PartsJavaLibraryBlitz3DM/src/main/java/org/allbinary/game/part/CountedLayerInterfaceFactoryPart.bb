; jpackage org.allbinary.game.part
; jclass CountedLayerInterfaceFactoryPart extends Object implements PartInterface UpdateMyFontInterface
; jfield CountedLayerInterfaceFactoryPart updateMyFontProcessor myFontProcessor animationInterface total totalString xOffset countedPickedUpLayerInterfaceFactory primitiveLongUtil
Global CountedLayerInterfaceFactoryPart__sinit% = 0
Global CountedLayerInterfaceFactoryPart__sv_NULL_COUNTED_LAYER_INTERFACE_FACTORY% = 0
Function CountedLayerInterfaceFactoryPart__sget_NULL_COUNTED_LAYER_INTERFACE_FACTORY%()
    CountedLayerInterfaceFactoryPart__clinit()
    Return CountedLayerInterfaceFactoryPart__sv_NULL_COUNTED_LAYER_INTERFACE_FACTORY
    Return 0
End Function
Function CountedLayerInterfaceFactoryPart__sset_NULL_COUNTED_LAYER_INTERFACE_FACTORY%(v%)
    CountedLayerInterfaceFactoryPart__clinit()
    CountedLayerInterfaceFactoryPart__sv_NULL_COUNTED_LAYER_INTERFACE_FACTORY = v
    Return v
    Return 0
End Function
Function CountedLayerInterfaceFactoryPart__clinit%()
    If (CountedLayerInterfaceFactoryPart__sinit <> 0) Then
        Return 0
    EndIf
    CountedLayerInterfaceFactoryPart__sinit = 1
    Object__clinit()
    CountedLayerInterfaceFactoryPart__sv_NULL_COUNTED_LAYER_INTERFACE_FACTORY = CountedLayerInterfaceFactoryPart__new_2(0, CountedPickedUpLayerInterfaceFactory__sget_NULL_COUNTED_PICKUP_LAYER_FACTORY())
    Return 0
    Return 0
End Function
Function CountedLayerInterfaceFactoryPart__initFields%(this%)
    CountedLayerInterfaceFactoryPart__uset_updateMyFontProcessor(this, UpdateMyFontProcessor__new_1(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CountedLayerInterfaceFactoryPart__uset_myFontProcessor(this, CountedLayerInterfaceFactoryPart__uget_updateMyFontProcessor(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CountedLayerInterfaceFactoryPart__uset_animationInterface(this, jm_getInstance_1__hI(NullAnimationFactory__s_getFactoryInstance_0(), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CountedLayerInterfaceFactoryPart__uset_totalString(this, jgetf_NULL_CHAR_ARRAY(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CountedLayerInterfaceFactoryPart__uset_countedPickedUpLayerInterfaceFactory(this, CountedPickedUpLayerInterfaceFactory__sget_NULL_COUNTED_PICKUP_LAYER_FACTORY())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CountedLayerInterfaceFactoryPart__init_2%(this%, p_total%, p_countedPickedUpLayerInterfaceFactory%)
    Local l_total%, l_countedPickedUpLayerInterfaceFactory%
    l_total = p_total
    l_countedPickedUpLayerInterfaceFactory = p_countedPickedUpLayerInterfaceFactory
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CountedLayerInterfaceFactoryPart__initFields(this)
    CountedLayerInterfaceFactoryPart__uset_primitiveLongUtil(this, PrimitiveLongUtil__s_createPowerOfTen_1__hI(1000))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_init_2__hIO__xint_CountedPickedUpLayerInterfaceFactory(this, l_total, l_countedPickedUpLayerInterfaceFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CountedLayerInterfaceFactoryPart__new_2%(p_total%, p_countedPickedUpLayerInterfaceFactory%)
    Local this%
    CountedLayerInterfaceFactoryPart__clinit()
    this = jnew(jcid_CountedLayerInterfaceFactoryPart, jsize_CountedLayerInterfaceFactoryPart)
    CountedLayerInterfaceFactoryPart__init_2(this, p_total, p_countedPickedUpLayerInterfaceFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CountedLayerInterfaceFactoryPart__m_updateMeasurement_1__pO%(this%, p_graphics%)
    Local l_graphics%, l_font%
    l_graphics = p_graphics
    l_font = jm_getFont_0(l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setXOffset_1__hI(this, (jm_charsWidth_3__hAII(l_font, CountedLayerInterfaceFactoryPart__uget_totalString(this), 0, jm_getCurrentTotalDigits_0(CountedLayerInterfaceFactoryPart__uget_primitiveLongUtil(this))) + (jishr(jm_getSize_0(l_font), 1))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CountedLayerInterfaceFactoryPart__uset_myFontProcessor(this, MyFontProcessor__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CountedLayerInterfaceFactoryPart__m_init_2__pIO%(this%, p_total%, p_countedPickedUpLayerInterfaceFactory%)
    Local l_total%, l_countedPickedUpLayerInterfaceFactory%
    l_total = p_total
    l_countedPickedUpLayerInterfaceFactory = p_countedPickedUpLayerInterfaceFactory
    jm_setCountedPickedUpLayerInterfaceFactory_1__hO__xCountedPickedUpLayerInterfaceFactory(this, l_countedPickedUpLayerInterfaceFactory)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CountedLayerInterfaceFactoryPart__uset_total(this, l_total)
    Return 0
    Return 0
End Function
Function CountedLayerInterfaceFactoryPart__m_getInstance_4__pOIII%(this%, p_hashtable%, p_x%, p_y%, p_z%)
    Local l_hashtable%, l_x%, l_y%, l_z%
    l_hashtable = p_hashtable
    l_x = p_x
    l_y = p_y
    l_z = p_z
    If (CountedLayerInterfaceFactoryPart__uget_total(this) > 0) Then
        jm_setTotal_1__hI(this, (CountedLayerInterfaceFactoryPart__uget_total(this) - 1))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return jm_getNextInstance_4__hOIII__xABHashtable_int_int_int(jm_getCountedPickedUpLayerInterfaceFactory_0(this), l_hashtable, l_x, l_y, l_z)
    Else
        jthrow(Exception__new_1(jr_str(jls_fd01e41b821a1360)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function CountedLayerInterfaceFactoryPart__m_getTotal_0%(this%)
    Return CountedLayerInterfaceFactoryPart__uget_total(this)
    Return 0
    Return 0
End Function
Function CountedLayerInterfaceFactoryPart__m_setTotal_1__pI%(this%, p_total%)
    Local l_total%
    l_total = p_total
    CountedLayerInterfaceFactoryPart__uset_total(this, l_total)
    CountedLayerInterfaceFactoryPart__uset_totalString(this, jm_getCharArray_1__hI(CountedLayerInterfaceFactoryPart__uget_primitiveLongUtil(this), l_total))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CountedLayerInterfaceFactoryPart__uset_myFontProcessor(this, CountedLayerInterfaceFactoryPart__uget_updateMyFontProcessor(this))
    Return 0
    Return 0
End Function
Function CountedLayerInterfaceFactoryPart__m_paint_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    jm_process_1__hO__xGraphics(CountedLayerInterfaceFactoryPart__uget_myFontProcessor(this), l_graphics)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CountedLayerInterfaceFactoryPart__m_paintThreed_1__pO%(this%, p_graphics%)
    Local l_graphics%
    l_graphics = p_graphics
    Return 0
    Return 0
End Function
Function CountedLayerInterfaceFactoryPart__m_getAnimationInterface_0%(this%)
    Return CountedLayerInterfaceFactoryPart__uget_animationInterface(this)
    Return 0
    Return 0
End Function
Function CountedLayerInterfaceFactoryPart__m_setAnimationInterface_1__pO%(this%, p_animationInterface%)
    Local l_animationInterface%
    l_animationInterface = p_animationInterface
    CountedLayerInterfaceFactoryPart__uset_animationInterface(this, l_animationInterface)
    Return 0
    Return 0
End Function
Function CountedLayerInterfaceFactoryPart__m_getXOffset_0%(this%)
    Return CountedLayerInterfaceFactoryPart__uget_xOffset(this)
    Return 0
    Return 0
End Function
Function CountedLayerInterfaceFactoryPart__m_setXOffset_1__pI%(this%, p_totalStringWidth%)
    Local l_totalStringWidth%
    l_totalStringWidth = p_totalStringWidth
    CountedLayerInterfaceFactoryPart__uset_xOffset(this, l_totalStringWidth)
    Return 0
    Return 0
End Function
Function CountedLayerInterfaceFactoryPart__m_getTotalString_0%(this%)
    Return CountedLayerInterfaceFactoryPart__uget_totalString(this)
    Return 0
    Return 0
End Function
Function CountedLayerInterfaceFactoryPart__m_getCountedPickedUpLayerInterfaceFactory_0%(this%)
    Return CountedLayerInterfaceFactoryPart__uget_countedPickedUpLayerInterfaceFactory(this)
    Return 0
    Return 0
End Function
Function CountedLayerInterfaceFactoryPart__m_setCountedPickedUpLayerInterfaceFactory_1__pO%(this%, p_countedPickedUpLayerInterfaceFactory%)
    Local l_countedPickedUpLayerInterfaceFactory%
    l_countedPickedUpLayerInterfaceFactory = p_countedPickedUpLayerInterfaceFactory
    CountedLayerInterfaceFactoryPart__uset_countedPickedUpLayerInterfaceFactory(this, l_countedPickedUpLayerInterfaceFactory)
    Return 0
    Return 0
End Function
; jstr jls_fd01e41b821a1360 "No more left. Could use a listener to automatically remove"

