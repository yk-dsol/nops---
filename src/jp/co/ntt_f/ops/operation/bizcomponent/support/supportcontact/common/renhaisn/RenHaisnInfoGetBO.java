package jp.co.ntt_f.ops.operation.bizcomponent.support.supportcontact.common.renhaisn;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 連絡情報配信情報取得用BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 */
public class RenHaisnInfoGetBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: RenHaisnInfoGetBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 対応基本IDが格納されるインデックスです。
     */
    public static final int INDEX_TAIOU_ID = 0;

    /**
     * 連絡先IDが格納されるインデックスです。
     */
    public static final int INDEX_RENRAKU_ID = 1;

    /**
     * ユーザIDです。
     */
    private String userId;

    /**
     * 連絡先情報検索条件リストです。対応基本IDと連絡先IDの組み合わせをリストで保持します。
     */
    private List conditions = new ArrayList();

    /**
     * 連絡・情報配信識別ＣＤです。
     */
    private int renHaisnSbtCd = NullValueConstants.INT_NULL;

    /**
     * 連絡区分です。
     */
    private int renrakuKbn = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public RenHaisnInfoGetBO() {
        super();
    }

    /**
     * <p>[概 要] 連絡先情報検索条件リストを返します。</p>
     * <p>[詳 細] 対応基本ＩＤと連絡先ＩＤを保持した配列が格納されたリストを返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡先情報検索条件リスト
     */
    public List getConditions() {
        return conditions;
    }

    /**
     * <p>[概 要] 対応基本IDと連絡先IDを検索条件として設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param taiouId 対応基本ID
     * @param renrakuId 連絡先ID
     */
    public void addConditions(Long taiouId, String renrakuId) {
        Object[] newConditaions = {taiouId, renrakuId};
        conditions.add(newConditaions);
    }


    /**
     * <p>[概 要] 対応基本IDと連絡先IDの検索条件が存在するかををチェックし、返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索条件が存在するならtrue、存在しない場合はfalse
     */
    public boolean hasConditions() {
        return !conditions.isEmpty();
    }

    /**
     * <p>[概 要] 連絡・情報配信識別ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 連絡・情報配信識別ＣＤ
     */
    public int getRenHaisnSbtCd() {
        return renHaisnSbtCd;
    }

    /**
     * <p>[概 要] 連絡・情報配信識別ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoSibtCd 連絡・情報配信識別ＣＤ
     */
    public void setRenHaisnSbtCd(int newKeihoSibtCd) {
        renHaisnSbtCd = newKeihoSibtCd;
    }

    /**
     * <p>[概 要] ユーザIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] ユーザIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザID
     */
    public void setUserId(String newUserId) {
        this.userId = newUserId;
    }

    /**
     * <p>[概 要] 連絡区分を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return renrakuKbn
     */
    public int getRenrakuKbn() {
        return renrakuKbn;
    }

    /**
     * <p>[概 要] 連絡区分を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRenrakuKbn 連絡区分
     */
    public void setRenrakuKbn(int newRenrakuKbn) {
        renrakuKbn = newRenrakuKbn;
    }
}

/*
 * $Log: RenHaisnInfoGetBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
