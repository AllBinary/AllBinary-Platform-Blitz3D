; jpackage org.allbinary.business.entry
; jclass EntryData extends Object
; jfield EntryData ID ENCRYPTION TIMECREATED LASTMODIFIED DEFAULT SPECIAL ENABLE YES NO
Global EntryData__sinit% = 0
Global EntryData__sv_instance% = 0
Function EntryData__sget_instance%()
    EntryData__clinit()
    Return EntryData__sv_instance
    Return 0
End Function
Function EntryData__sset_instance%(v%)
    EntryData__clinit()
    EntryData__sv_instance = v
    Return v
    Return 0
End Function
Function EntryData__clinit%()
    If (EntryData__sinit <> 0) Then
        Return 0
    EndIf
    EntryData__sinit = 1
    Object__clinit()
    EntryData__sv_instance = EntryData__new_0()
    Return 0
    Return 0
End Function
Function EntryData__initFields%(this%)
    EntryData__uset_ID(this, jr_str(jls_c07c2fc6aac38ee8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    EntryData__uset_ENCRYPTION(this, jr_str(jls_4b9fb54b81687130))
    If (jexc <> 0) Then
        Return 0
    EndIf
    EntryData__uset_TIMECREATED(this, jr_str(jls_829c48dedc13d65d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    EntryData__uset_LASTMODIFIED(this, jr_str(jls_0a5dc2c087f97fec))
    If (jexc <> 0) Then
        Return 0
    EndIf
    EntryData__uset_DEFAULT(this, jr_str(jls_a9d9df410e20b72e))
    If (jexc <> 0) Then
        Return 0
    EndIf
    EntryData__uset_SPECIAL(this, jr_str(jls_f5a86483ce6a8053))
    If (jexc <> 0) Then
        Return 0
    EndIf
    EntryData__uset_ENABLE(this, jr_str(jls_2e14da4833ba69b5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    EntryData__uset_YES(this, jr_str(jls_93cba07454f06a4a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    EntryData__uset_NO(this, jr_str(jls_bafd7322c6e97d25))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function EntryData__s_getInstance_0%()
    EntryData__clinit()
    Return EntryData__sget_instance()
    Return 0
    Return 0
End Function
Function EntryData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    EntryData__initFields(this)
    Return 0
    Return 0
End Function
Function EntryData__new_0%()
    Local this%
    EntryData__clinit()
    this = jnew(jcid_EntryData, jsize_EntryData)
    EntryData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_0a5dc2c087f97fec "ENTRY_LASTMODIFIED"
; jstr jls_2e14da4833ba69b5 "ENTRY_ENABLE"
; jstr jls_4b9fb54b81687130 "ENTRY_ENCRYPTION"
; jstr jls_829c48dedc13d65d "ENTRY_TIMECREATED"
; jstr jls_93cba07454f06a4a "Yes"
; jstr jls_a9d9df410e20b72e "ENTRY_DEFAULT"
; jstr jls_bafd7322c6e97d25 "No"
; jstr jls_c07c2fc6aac38ee8 "ENTRY_ID"
; jstr jls_f5a86483ce6a8053 "ENTRY_SPECIAL"

