; jpackage org.allbinary.logic.system.hardware.components
; jclass ComponentFactory extends Object
; jfield ComponentFactory VGA IDE SCSI BRIDGE ETHERNET USB MULTIMEDIA PCI RAID SMBUS PIC Class UNKNOWN
Global ComponentFactory__sinit% = 0
Global ComponentFactory__sv_instance% = 0
Function ComponentFactory__sget_instance%()
    ComponentFactory__clinit()
    Return ComponentFactory__sv_instance
    Return 0
End Function
Function ComponentFactory__sset_instance%(v%)
    ComponentFactory__clinit()
    ComponentFactory__sv_instance = v
    Return v
    Return 0
End Function
Function ComponentFactory__clinit%()
    If (ComponentFactory__sinit <> 0) Then
        Return 0
    EndIf
    ComponentFactory__sinit = 1
    Object__clinit()
    ComponentFactory__sv_instance = ComponentFactory__new_0()
    Return 0
    Return 0
End Function
Function ComponentFactory__initFields%(this%)
    ComponentFactory__uset_VGA(this, Component__new_1(jr_str(jls_db4371197d1f58c7)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ComponentFactory__uset_IDE(this, Component__new_1(jr_str(jls_581d6381f3f35e4f)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ComponentFactory__uset_SCSI(this, Component__new_1(jr_str(jls_87e05c1a936fe8f0)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ComponentFactory__uset_BRIDGE(this, Component__new_1(jr_str(jls_98ac6b4b086b5a2f)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ComponentFactory__uset_ETHERNET(this, Component__new_1(jr_str(jls_be2ae05fb04ddcf6)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ComponentFactory__uset_USB(this, Component__new_1(jr_str(jls_7aca5ec618f73173)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ComponentFactory__uset_MULTIMEDIA(this, Component__new_1(jr_str(jls_2f56b4f336dc97ed)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ComponentFactory__uset_PCI(this, Component__new_1(jr_str(jls_c89b74e7544d782d)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ComponentFactory__uset_RAID(this, Component__new_1(jr_str(jls_cf91513c6fc63ceb)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ComponentFactory__uset_SMBUS(this, Component__new_1(jr_str(jls_505595e47960e859)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ComponentFactory__uset_PIC(this, Component__new_1(jr_str(jls_cd85be631dff7b97)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ComponentFactory__uset_Class(this, Component__new_1(jr_str(jls_9bd81329febf6efe)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    ComponentFactory__uset_UNKNOWN(this, Component__new_1(jgetf_UNKNOWN(CommonStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ComponentFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ComponentFactory__initFields(this)
    Return 0
End Function
Function ComponentFactory__new_0%()
    Local this%
    ComponentFactory__clinit()
    this = jnew(jcid_ComponentFactory, jsize_ComponentFactory)
    ComponentFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ComponentFactory__s_getInstance_0%()
    ComponentFactory__clinit()
    Return ComponentFactory__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_2f56b4f336dc97ed "Multimedia"
; jstr jls_505595e47960e859 "SMBus"
; jstr jls_581d6381f3f35e4f "IDE"
; jstr jls_7aca5ec618f73173 "USB"
; jstr jls_87e05c1a936fe8f0 "SCSI"
; jstr jls_98ac6b4b086b5a2f "bridge"
; jstr jls_9bd81329febf6efe "Class"
; jstr jls_be2ae05fb04ddcf6 "Ethernet"
; jstr jls_c89b74e7544d782d "PCI"
; jstr jls_cd85be631dff7b97 "PIC"
; jstr jls_cf91513c6fc63ceb "RAID"
; jstr jls_db4371197d1f58c7 "VGA"

