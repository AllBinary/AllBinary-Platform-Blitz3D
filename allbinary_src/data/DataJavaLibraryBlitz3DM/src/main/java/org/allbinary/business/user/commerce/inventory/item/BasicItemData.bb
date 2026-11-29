; jpackage org.allbinary.business.user.commerce.inventory.item
; jclass BasicItemData extends Object
; jfield BasicItemData ITEM TOTAL ID NUMBER INBASKETS WEIGHT NEWORUSED SUMMARY DISTRIBUTOR IDUSEDBYDISTRIBUTOR PRODUCEDBY PRODUCTIONDATE STARTPRODUCTIONDATE DESCRIPTION KEYWORDS CATEGORY TYPE IMAGE SMALLIMAGE MEDIUMIMAGE LARGEIMAGE PRICE COMMENT CUSTOMS DOWNLOADS GROUPS OPTIONS PERMISSIONS SPECIALS
Global BasicItemData__sinit% = 0
Global BasicItemData__sv_instance% = 0
Function BasicItemData__sget_instance%()
    BasicItemData__clinit()
    Return BasicItemData__sv_instance
    Return 0
End Function
Function BasicItemData__sset_instance%(v%)
    BasicItemData__clinit()
    BasicItemData__sv_instance = v
    Return v
    Return 0
End Function
Function BasicItemData__clinit%()
    If (BasicItemData__sinit <> 0) Then
        Return 0
    EndIf
    BasicItemData__sinit = 1
    Object__clinit()
    BasicItemData__sv_instance = BasicItemData__new_0()
    Return 0
    Return 0
End Function
Function BasicItemData__initFields%(this%)
    BasicItemData__uset_ITEM(this, jr_str(jls_67925cb3a4f4ed1a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_TOTAL(this, jr_str(jls_119d5424400d84be))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_ID(this, jr_str(jls_adcd496b973c27d2))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_NUMBER(this, jr_str(jls_127478e807ee4cf7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_INBASKETS(this, jr_str(jls_d1d0ea2c0cf66205))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_WEIGHT(this, jr_str(jls_5d00dad13889e016))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_NEWORUSED(this, jr_str(jls_22d113e715af915c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_SUMMARY(this, jr_str(jls_b2d61792a5963e11))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_DISTRIBUTOR(this, jr_str(jls_41b190f18c015d8d))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_IDUSEDBYDISTRIBUTOR(this, jr_str(jls_d03afc52604c4006))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_PRODUCEDBY(this, jr_str(jls_4c134ce1bfd5eea5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_PRODUCTIONDATE(this, jr_str(jls_17fb8680883c6192))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_STARTPRODUCTIONDATE(this, jr_str(jls_804bd4ef140ee5a4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_DESCRIPTION(this, jr_str(jls_2bfb727f7bea06a0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_KEYWORDS(this, jr_str(jls_a70e3f87623ae3d3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_CATEGORY(this, jr_str(jls_7a015c2479f9e1bf))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_TYPE(this, jr_str(jls_bdd7caf3e2978781))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_IMAGE(this, jr_str(jls_ac1242e9ae00c4f1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_SMALLIMAGE(this, jr_str(jls_797243bc2c32f366))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_MEDIUMIMAGE(this, jr_str(jls_d799380a81f4f8ab))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_LARGEIMAGE(this, jr_str(jls_45c7ec7740bd0b08))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_PRICE(this, jr_str(jls_8e4cfc0cbf532222))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_COMMENT(this, jr_str(jls_977308b8d2a35a12))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_CUSTOMS(this, jr_str(jls_543fa287c93c144f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_DOWNLOADS(this, jr_str(jls_281a00398a9aa913))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_GROUPS(this, jr_str(jls_6487a37afb653769))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_OPTIONS(this, jr_str(jls_f1edd98b491280f0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_PERMISSIONS(this, jr_str(jls_942fef6ff8443e3f))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicItemData__uset_SPECIALS(this, jr_str(jls_bfeafe69202a1f54))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicItemData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicItemData__initFields(this)
    Return 0
End Function
Function BasicItemData__new_0%()
    Local this%
    BasicItemData__clinit()
    this = jnew(jcid_BasicItemData, jsize_BasicItemData)
    BasicItemData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicItemData__s_getInstance_0%()
    BasicItemData__clinit()
    Return BasicItemData__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_119d5424400d84be "BASICITEM_TOTAL"
; jstr jls_127478e807ee4cf7 "BASICITEM_NUMBER"
; jstr jls_17fb8680883c6192 "BASICITEM_PRODUCTIONDATE"
; jstr jls_22d113e715af915c "BASICITEM_NEW_OR_USED"
; jstr jls_281a00398a9aa913 "BASICITEM_DOWNLOADS"
; jstr jls_2bfb727f7bea06a0 "BASICITEM_DESCRIPTION"
; jstr jls_41b190f18c015d8d "BASICITEM_DISTRIBUTOR"
; jstr jls_45c7ec7740bd0b08 "BASICITEM_LARGE_IMG"
; jstr jls_4c134ce1bfd5eea5 "BASICITEM_PRODUCEDBY"
; jstr jls_543fa287c93c144f "BASICITEM_CUSTOMS"
; jstr jls_5d00dad13889e016 "BASICITEM_WEIGHT"
; jstr jls_6487a37afb653769 "BASICITEM_GROUPS"
; jstr jls_67925cb3a4f4ed1a "BASICITEM"
; jstr jls_797243bc2c32f366 "BASICITEM_SMALL_IMG"
; jstr jls_7a015c2479f9e1bf "BASICITEM_CATEGORY"
; jstr jls_804bd4ef140ee5a4 "BASICITEM_STARTPRODUCTIONDATE"
; jstr jls_8e4cfc0cbf532222 "BASICITEM_PRICE"
; jstr jls_942fef6ff8443e3f "BASICITEM_PERMISSIONS"
; jstr jls_977308b8d2a35a12 "BASICITEM_COMMENT"
; jstr jls_a70e3f87623ae3d3 "BASICITEM_KEYWORDS"
; jstr jls_ac1242e9ae00c4f1 "BASICITEM_IMG"
; jstr jls_adcd496b973c27d2 "BASICITEM_ID"
; jstr jls_b2d61792a5963e11 "BASICITEM_SUMMARY"
; jstr jls_bdd7caf3e2978781 "BASICITEM_TYPE"
; jstr jls_bfeafe69202a1f54 "BASICITEM_SPECIALS"
; jstr jls_d03afc52604c4006 "BASICITEM_IDUSEDBYDISTRIBUTOR"
; jstr jls_d1d0ea2c0cf66205 "BASICITEM_IN_BASKETS"
; jstr jls_d799380a81f4f8ab "BASICITEM_MEDIUM_IMG"
; jstr jls_f1edd98b491280f0 "BASICITEM_OPTIONS"

