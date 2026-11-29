; jpackage org.allbinary.game.configuration.persistance
; jclass PersistanceStrings extends Object
; jfield PersistanceStrings SAVING NUMBER_OF_RECORDS LOADING_ID LOAD_ALL DELETING_WITH_ID CLOSING_RECORDSTORE NOT_SAVING ERROR_LOADING ERROR_LOADING_ID ID GAME_ACTION_INPUT
Global PersistanceStrings__sinit% = 0
Global PersistanceStrings__sv_instance% = 0
Function PersistanceStrings__sget_instance%()
    PersistanceStrings__clinit()
    Return PersistanceStrings__sv_instance
    Return 0
End Function
Function PersistanceStrings__sset_instance%(v%)
    PersistanceStrings__clinit()
    PersistanceStrings__sv_instance = v
    Return v
    Return 0
End Function
Function PersistanceStrings__clinit%()
    If (PersistanceStrings__sinit <> 0) Then
        Return 0
    EndIf
    PersistanceStrings__sinit = 1
    Object__clinit()
    PersistanceStrings__sv_instance = PersistanceStrings__new_0()
    Return 0
    Return 0
End Function
Function PersistanceStrings__initFields%(this%)
    PersistanceStrings__uset_SAVING(this, jr_str(jls_d352e8ff2d7b9764))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PersistanceStrings__uset_NUMBER_OF_RECORDS(this, jr_str(jls_63eaf56542d27c53))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PersistanceStrings__uset_LOADING_ID(this, jr_str(jls_25226cb971a0a4d2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PersistanceStrings__uset_LOAD_ALL(this, jr_str(jls_bb847fafdb6a081b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PersistanceStrings__uset_DELETING_WITH_ID(this, jr_str(jls_a7b04189ba4bf1f3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PersistanceStrings__uset_CLOSING_RECORDSTORE(this, jr_str(jls_2f956cbbdb85d549))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PersistanceStrings__uset_NOT_SAVING(this, jr_str(jls_e54ca3ab19691730))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PersistanceStrings__uset_ERROR_LOADING(this, jr_str(jls_8c1acf34c8e7bba3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PersistanceStrings__uset_ERROR_LOADING_ID(this, jr_str(jls_ebd5d6c70e59b4e6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PersistanceStrings__uset_ID(this, jr_str(jls_2d8d059878005ea5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    PersistanceStrings__uset_GAME_ACTION_INPUT(this, jr_str(jls_4cd1f3b1c841f827))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PersistanceStrings__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return PersistanceStrings__initFields(this)
    Return 0
End Function
Function PersistanceStrings__new_0%()
    Local this%
    PersistanceStrings__clinit()
    this = jnew(jcid_PersistanceStrings, jsize_PersistanceStrings)
    PersistanceStrings__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PersistanceStrings__s_getInstance_0%()
    PersistanceStrings__clinit()
    Return PersistanceStrings__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_25226cb971a0a4d2 "Loading data with id: "
; jstr jls_2d8d059878005ea5 " id: "
; jstr jls_2f956cbbdb85d549 "Closing RecordStore"
; jstr jls_4cd1f3b1c841f827 " GameActionInput: "
; jstr jls_63eaf56542d27c53 "Number of records: "
; jstr jls_8c1acf34c8e7bba3 "Error Loading gameActionInput: "
; jstr jls_a7b04189ba4bf1f3 "Deleting data with id: "
; jstr jls_bb847fafdb6a081b "loadAll"
; jstr jls_d352e8ff2d7b9764 "Saving: "
; jstr jls_e54ca3ab19691730 "Not Saving: "
; jstr jls_ebd5d6c70e59b4e6 "Error Loading id: "

