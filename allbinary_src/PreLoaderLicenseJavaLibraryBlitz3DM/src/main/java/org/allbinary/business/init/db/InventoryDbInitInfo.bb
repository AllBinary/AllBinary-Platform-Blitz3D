; jpackage org.allbinary.business.init.db
; jclass InventoryDbInitInfo extends DbInitInfo
Global InventoryDbInitInfo__sinit% = 0
Global InventoryDbInitInfo__sv_INITFILE% = 0
Function InventoryDbInitInfo__sget_INITFILE%()
    InventoryDbInitInfo__clinit()
    Return InventoryDbInitInfo__sv_INITFILE
    Return 0
End Function
Function InventoryDbInitInfo__sset_INITFILE%(v%)
    InventoryDbInitInfo__clinit()
    InventoryDbInitInfo__sv_INITFILE = v
    Return v
    Return 0
End Function
Function InventoryDbInitInfo__clinit%()
    If (InventoryDbInitInfo__sinit <> 0) Then
        Return 0
    EndIf
    InventoryDbInitInfo__sinit = 1
    DbInitInfo__clinit()
    InventoryDbInitInfo__sv_INITFILE = jr_str(jls_57bbab22a2612f0d)
    Return 0
    Return 0
End Function
Function InventoryDbInitInfo__initFields%(this%)
    Return 0
    Return 0
End Function
Function InventoryDbInitInfo__init_0%(this%)
    DbInitInfo__init_2(this, InventoryDbInitInfo__uget_INITFILE(this), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryDbInitInfo__initFields(this)
    Return 0
    Return 0
End Function
Function InventoryDbInitInfo__new_0%()
    Local this%
    InventoryDbInitInfo__clinit()
    this = jnew(jcid_InventoryDbInitInfo, jsize_InventoryDbInitInfo)
    InventoryDbInitInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InventoryDbInitInfo__init_1%(this%, p_read%)
    Local l_read%
    l_read = p_read
    DbInitInfo__init_2(this, InventoryDbInitInfo__uget_INITFILE(this), l_read)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventoryDbInitInfo__initFields(this)
    Return 0
    Return 0
End Function
Function InventoryDbInitInfo__new_1%(p_read%)
    Local this%
    InventoryDbInitInfo__clinit()
    this = jnew(jcid_InventoryDbInitInfo, jsize_InventoryDbInitInfo)
    InventoryDbInitInfo__init_1(this, p_read)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_57bbab22a2612f0d "inventorydbinitdata.dat"

