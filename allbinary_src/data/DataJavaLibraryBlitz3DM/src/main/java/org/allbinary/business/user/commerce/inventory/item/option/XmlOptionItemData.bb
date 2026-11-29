; jpackage org.allbinary.business.user.commerce.inventory.item.option
; jclass XmlOptionItemData extends Object
Global XmlOptionItemData__sinit% = 0
Global XmlOptionItemData__sv_XML_FILE_STATUS% = 0
Function XmlOptionItemData__sget_XML_FILE_STATUS%()
    XmlOptionItemData__clinit()
    Return XmlOptionItemData__sv_XML_FILE_STATUS
    Return 0
End Function
Function XmlOptionItemData__sset_XML_FILE_STATUS%(v%)
    XmlOptionItemData__clinit()
    XmlOptionItemData__sv_XML_FILE_STATUS = v
    Return v
    Return 0
End Function
Global XmlOptionItemData__sv_OPTION_XML_FILE% = 0
Function XmlOptionItemData__sget_OPTION_XML_FILE%()
    XmlOptionItemData__clinit()
    Return XmlOptionItemData__sv_OPTION_XML_FILE
    Return 0
End Function
Function XmlOptionItemData__sset_OPTION_XML_FILE%(v%)
    XmlOptionItemData__clinit()
    XmlOptionItemData__sv_OPTION_XML_FILE = v
    Return v
    Return 0
End Function
Function XmlOptionItemData__clinit%()
    If (XmlOptionItemData__sinit <> 0) Then
        Return 0
    EndIf
    XmlOptionItemData__sinit = 1
    Object__clinit()
    XmlOptionItemData__sv_XML_FILE_STATUS = jr_str(jls_d8a73b09a13db17b)
    XmlOptionItemData__sv_OPTION_XML_FILE = jr_str(jls_373d97b5965e11d3)
    Return 0
    Return 0
End Function
Function XmlOptionItemData__initFields%(this%)
    Return 0
    Return 0
End Function
Function XmlOptionItemData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return XmlOptionItemData__initFields(this)
    Return 0
End Function
Function XmlOptionItemData__new_0%()
    Local this%
    XmlOptionItemData__clinit()
    this = jnew(jcid_XmlOptionItemData, jsize_XmlOptionItemData)
    XmlOptionItemData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_373d97b5965e11d3 "XMLOPTIONITEM_OPTION_XML_FILE"
; jstr jls_d8a73b09a13db17b "XMLOPTIONITEM_XML_FILE_STATUS"

