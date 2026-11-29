; jpackage views.generic.inventory
; jclass InventorySearchLoopInfo extends Object
; jfield InventorySearchLoopInfo lastPage currentPage numberOfResultsOnCurrentPage numberOfResults CURRENT NUM LAST
Global InventorySearchLoopInfo__sinit% = 0
Function InventorySearchLoopInfo__clinit%()
    If (InventorySearchLoopInfo__sinit <> 0) Then
        Return 0
    EndIf
    InventorySearchLoopInfo__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function InventorySearchLoopInfo__initFields%(this%)
    InventorySearchLoopInfo__uset_lastPage(this, ($FFFFFFFF))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventorySearchLoopInfo__uset_currentPage(this, ($FFFFFFFF))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventorySearchLoopInfo__uset_numberOfResultsOnCurrentPage(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventorySearchLoopInfo__uset_numberOfResults(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventorySearchLoopInfo__uset_CURRENT(this, jr_str(jls_50860c3581d27512))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventorySearchLoopInfo__uset_NUM(this, jr_str(jls_4ceb6be642a0aa33))
    If (jexc <> 0) Then
        Return 0
    EndIf
    InventorySearchLoopInfo__uset_LAST(this, jr_str(jls_b03ebd8fc1d457b4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InventorySearchLoopInfo__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return InventorySearchLoopInfo__initFields(this)
    Return 0
End Function
Function InventorySearchLoopInfo__new_0%()
    Local this%
    InventorySearchLoopInfo__clinit()
    this = jnew(jcid_InventorySearchLoopInfo, jsize_InventorySearchLoopInfo)
    InventorySearchLoopInfo__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InventorySearchLoopInfo__m_toString_0%(this%)
    Local l_stringBuffer%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, InventorySearchLoopInfo__uget_CURRENT(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, InventorySearchLoopInfo__uget_currentPage(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, InventorySearchLoopInfo__uget_NUM(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, InventorySearchLoopInfo__uget_numberOfResults(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, InventorySearchLoopInfo__uget_LAST(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_appendint_1__hI(l_stringBuffer, InventorySearchLoopInfo__uget_lastPage(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_4ceb6be642a0aa33 " num: "
; jstr jls_50860c3581d27512 "current: "
; jstr jls_b03ebd8fc1d457b4 " last: "

