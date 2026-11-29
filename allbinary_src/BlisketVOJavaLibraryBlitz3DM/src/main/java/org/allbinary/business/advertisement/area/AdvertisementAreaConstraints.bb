; jpackage org.allbinary.business.advertisement.area
; jclass AdvertisementAreaConstraints extends Object implements AdvertisementAreaConstraintsInterface
; jfield AdvertisementAreaConstraints displayInBrowserContraintsInterface twoDimensionConstraintsInterface
Global AdvertisementAreaConstraints__sinit% = 0
Function AdvertisementAreaConstraints__clinit%()
    If (AdvertisementAreaConstraints__sinit <> 0) Then
        Return 0
    EndIf
    AdvertisementAreaConstraints__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function AdvertisementAreaConstraints__initFields%(this%)
    Return 0
    Return 0
End Function
Function AdvertisementAreaConstraints__init_1%(this%, p_document%)
    Local l_document%, l_node%
    l_document = p_document
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementAreaConstraints__initFields(this)
    l_node = DomSearchHelper__s_getNode_2__hSU(jgetf_NAME(AdvertisementAreaData__s_getInstance_0()), jm_getChildNodes_0(l_document))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementAreaConstraints__uset_displayInBrowserContraintsInterface(this, DisplayInBrowserContraints__new_1(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdvertisementAreaConstraints__uset_twoDimensionConstraintsInterface(this, TwoDimensionalConstraint__new_1(l_node))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdvertisementAreaConstraints__new_1%(p_document%)
    Local this%
    AdvertisementAreaConstraints__clinit()
    this = jnew(jcid_AdvertisementAreaConstraints, jsize_AdvertisementAreaConstraints)
    AdvertisementAreaConstraints__init_1(this, p_document)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdvertisementAreaConstraints__m_setDisplayInBrowserContraints_1__pO%(this%, p_displayInBrowserContraintsInterface%)
    Local l_displayInBrowserContraintsInterface%
    l_displayInBrowserContraintsInterface = p_displayInBrowserContraintsInterface
    AdvertisementAreaConstraints__uset_displayInBrowserContraintsInterface(this, l_displayInBrowserContraintsInterface)
    Return 0
    Return 0
End Function
Function AdvertisementAreaConstraints__m_getTwoDimensionContraints_1__pO%(this%, p_twoDimensionConstraintsInterface%)
    Local l_twoDimensionConstraintsInterface%
    l_twoDimensionConstraintsInterface = p_twoDimensionConstraintsInterface
    AdvertisementAreaConstraints__uset_twoDimensionConstraintsInterface(this, l_twoDimensionConstraintsInterface)
    Return 0
    Return 0
End Function
Function AdvertisementAreaConstraints__m_getDisplayInBrowserContraints_0%(this%)
    Return AdvertisementAreaConstraints__uget_displayInBrowserContraintsInterface(this)
    Return 0
    Return 0
End Function
Function AdvertisementAreaConstraints__m_getTwoDimensionContraints_0%(this%)
    Return AdvertisementAreaConstraints__uget_twoDimensionConstraintsInterface(this)
    Return 0
    Return 0
End Function

