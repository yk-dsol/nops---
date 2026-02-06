package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.fixedgetinforeflect;


/**
 * <p>[概 要] 振分グループ判定格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/09/15 CWK2-0150 MA 対応。
 *            2011/06/27 故障管理ID:0001205 対応。</p>
 * <p>Copyright(c) 2005, 2011 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/09/15 鈴木 加奈 CWK2-0150 MA 故障対応
 * @author 2011/06/27 方 頴慧 故障管理ID:0001205 対応
 */
public final class DistrbGroupJudgeBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DistrbGroupJudgeBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * コンテキストへ設定する際に指定するキーです。
     */
    public static final String PARAM_KEY = "DISTRB_GROUP_JUDGE_BO";

    /**
     * 「設備運転状態、蓄電池名称」の機能CDです。
     */
    public static final String UNTEN_TM_BATTNM = "A1501";

    /**
     * 「作業計画、特定作業フラグ更新」の機能CDです。
     */
    public static final String KIKIBILL_TOKUTEIFLG_SAGYO = "A1502";

    /**
     * 「装置・供給先対応」の機能CDです。
     */
    public static final String SOTI_KYOKYU = "A1503";

    /**
     * 「業拡装置フラグ更新」の機能CDです。
     */
    public static final String KIKIBILL_GYKSOTIFLG = "A1504";

    /**
     * 「全国共通情報取得」の機能CDです。
     */
    public static final String COM_REQ = "A1505";

    // CWK2-0150 MA 追加開始
    /**
     * 「設備管理情報削除」の機能CDです。
     */
    public static final String EQUIP_MANAGE_INFO = "A1506";
    // CWK2-0150 MA 追加終了

    // 故障管理ID:0001205 追加開始
    /**
     * 「B系共有警報削除」の機能CDです。
     */
    public static final String COM_ALARM_B_DEL = "A1507";
    // 故障管理ID:0001205 追加終了

    /**
     * 機能CDです。
     */
    private String kinouCd;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKinouCd 機能CD
     */
    DistrbGroupJudgeBO(String newKinouCd) {
        kinouCd = newKinouCd;
    }

    /**
     * <p>[概 要] 処理が「設備運転状態、蓄電池名称」であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理が「設備運転状態、蓄電池名称」の場合 true、そうでなければ false
     */
    boolean isUntenTmBattNm() {
        if (kinouCd.equals(UNTEN_TM_BATTNM)) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 処理が「作業計画、特定作業フラグ更新」であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理が「作業計画、特定作業フラグ更新」の場合 true、そうでなければ false
     */
    boolean isKikibillTokuteiFlgSagyo() {
        if (kinouCd.equals(KIKIBILL_TOKUTEIFLG_SAGYO)) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 処理が「装置・供給先対応」であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理が「装置・供給先対応」の場合 true、そうでなければ false
     */
    boolean isSotiKyokyu() {
        if (kinouCd.equals(SOTI_KYOKYU)) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 処理が「業拡装置フラグ更新」であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理が「業拡装置フラグ更新」の場合 true、そうでなければ false
     */
    boolean isKikibillGyksotiFlg() {
        if (kinouCd.equals(KIKIBILL_GYKSOTIFLG)) {
            return true;
        }
        return false;
    }

    /**
     * <p>[概 要] 処理が「全国共通情報取得」であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理が「全国共通情報取得」の場合 true、そうでなければ false
     */
    boolean isComReq() {
        if (kinouCd.equals(COM_REQ)) {
            return true;
        }
        return false;
    }

    // CWK2-0150 MA 追加開始
    /**
     * <p>[概 要] 処理が「設備管理情報削除」であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理が「設備管理情報削除」の場合 true、そうでなければ false
     */
    boolean isEquipManageInfo() {
        if (kinouCd.equals(EQUIP_MANAGE_INFO)) {
            return true;
        }
        return false;
    }
    // CWK2-0150 MA 追加終了

    // 故障管理ID:0001205 追加開始
    /**
     * <p>[概 要] 処理が「B系共有警報削除」であるかどうかを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理が「B系共有警報削除」の場合 true、そうでなければ false
     */
    boolean isComAlarmBkDel() {
        if (kinouCd.equals(COM_ALARM_B_DEL)) {
            return true;
        }
        return false;
    }
    // 故障管理ID:0001205 追加終了

    /**
     * <p>[概 要] 機能CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能CD
     */
    public String getKinouCd() {
        return kinouCd;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("kinouCd = ").append(kinouCd);
        return sb.toString();
    }
}

/*
 * $Log: DistrbGroupJudgeBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
