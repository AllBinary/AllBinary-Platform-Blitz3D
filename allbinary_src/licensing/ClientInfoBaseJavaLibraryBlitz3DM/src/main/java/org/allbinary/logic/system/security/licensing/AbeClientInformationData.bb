; jpackage org.allbinary.logic.system.security.licensing
; jclass AbeClientInformationData extends Object
; jfield AbeClientInformationData KEY NAME VERSION SPECIALNAME LICENSEID LICENSE_TYPE PREVIOUSLICENSEID OSNAME OSARCH OSVERSION OS HARDWARE LICENSESERVERS NEWLICENSE ISNEW SPECIAL
Global AbeClientInformationData__sinit% = 0
Global AbeClientInformationData__sv_instance% = 0
Function AbeClientInformationData__sget_instance%()
    AbeClientInformationData__clinit()
    Return AbeClientInformationData__sv_instance
    Return 0
End Function
Function AbeClientInformationData__sset_instance%(v%)
    AbeClientInformationData__clinit()
    AbeClientInformationData__sv_instance = v
    Return v
    Return 0
End Function
Function AbeClientInformationData__clinit%()
    If (AbeClientInformationData__sinit <> 0) Then
        Return 0
    EndIf
    AbeClientInformationData__sinit = 1
    Object__clinit()
    AbeClientInformationData__sv_instance = AbeClientInformationData__new_0()
    Return 0
    Return 0
End Function
Function AbeClientInformationData__initFields%(this%)
    AbeClientInformationData__uset_KEY(this, jr_str(jls_3b5949e0c26b8776))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeClientInformationData__uset_NAME(this, jr_str(jls_ad32e604e17467fc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeClientInformationData__uset_VERSION(this, jr_str(jls_021321e8c168ba3a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeClientInformationData__uset_SPECIALNAME(this, jr_str(jls_f8b8c849076ae882))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeClientInformationData__uset_LICENSEID(this, jr_str(jls_ae6e9a8bcdfe38e2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeClientInformationData__uset_LICENSE_TYPE(this, jr_str(jls_6d51e28320b684ba))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeClientInformationData__uset_PREVIOUSLICENSEID(this, jr_str(jls_21784a61d9bda012))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeClientInformationData__uset_OSNAME(this, jr_str(jls_b5ea8ccfe3a04275))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeClientInformationData__uset_OSARCH(this, jr_str(jls_85b02a9f4aab1731))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeClientInformationData__uset_OSVERSION(this, jr_str(jls_3bbc13a0cb05feb2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeClientInformationData__uset_OS(this, jr_str(jls_17bc10091293fdc5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeClientInformationData__uset_HARDWARE(this, jr_str(jls_39e0e6e3d8f3580d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeClientInformationData__uset_LICENSESERVERS(this, jr_str(jls_187fe7f1abd50d7b))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeClientInformationData__uset_NEWLICENSE(this, jr_str(jls_c97623b5269d9194))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeClientInformationData__uset_ISNEW(this, jr_str(jls_9a4b9b8853a212a9))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeClientInformationData__uset_SPECIAL(this, jr_str(jls_a72e4a34f10af98a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbeClientInformationData__s_getInstance_0%()
    AbeClientInformationData__clinit()
    Return AbeClientInformationData__sget_instance()
    Return 0
    Return 0
End Function
Function AbeClientInformationData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbeClientInformationData__initFields(this)
    Return 0
    Return 0
End Function
Function AbeClientInformationData__new_0%()
    Local this%
    AbeClientInformationData__clinit()
    this = jnew(jcid_AbeClientInformationData, jsize_AbeClientInformationData)
    AbeClientInformationData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_021321e8c168ba3a "VERSION"
; jstr jls_17bc10091293fdc5 "OS"
; jstr jls_187fe7f1abd50d7b "LICENSESERVERS"
; jstr jls_21784a61d9bda012 "PREVIOUSLICENSEID"
; jstr jls_39e0e6e3d8f3580d "HARDWARE"
; jstr jls_3b5949e0c26b8776 "KEY"
; jstr jls_3bbc13a0cb05feb2 "OSVERSION"
; jstr jls_6d51e28320b684ba "LICENSETYPE"
; jstr jls_85b02a9f4aab1731 "OSARCH"
; jstr jls_9a4b9b8853a212a9 "ISNEW"
; jstr jls_a72e4a34f10af98a "SPECIAL"
; jstr jls_ad32e604e17467fc "NAME"
; jstr jls_ae6e9a8bcdfe38e2 "LICENSEID"
; jstr jls_b5ea8ccfe3a04275 "OSNAME"
; jstr jls_c97623b5269d9194 "NEWLICENSE"
; jstr jls_f8b8c849076ae882 "SPECIALNAME"

