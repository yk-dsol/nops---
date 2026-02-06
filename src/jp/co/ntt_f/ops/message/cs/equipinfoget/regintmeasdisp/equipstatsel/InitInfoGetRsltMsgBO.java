package jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatsel;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;


/**
 * <p>[概 要] 初期情報取得結果電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public final class InitInfoGetRsltMsgBO extends AbstractEquipStatSelResponseMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitInfoGetRsltMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 設備状態記録件数です。
     */
    private int setubiStateCount;

    /**
     * 設備状態記録情報のスナップグループ管理ＩＤの配列です。
     */
    private long[] setubiStateSnapGId;

    /**
     * 設備状態記録情報のスナップ種別の配列です。
     */
    private String[] setubiStateSnapSbt;

    /**
     * 設備状態記録情報のスナップ種別名称の配列です。
     */
    private String[] setubiStateSnapSbtNm;

    /**
     * 設備状態記録情報の保護区分の配列です。
     */
    private int[] setubiStateHogoKbn;

    /**
     * 設備状態記録情報の記録日時の配列です。
     */
    private String[] setubiStateKirokuMdt;

    /**
     * 設備状態記録情報の組織アカウント名称の配列です。
     */
    protected String[] setubiStateStrNm;

    /**
     * 設備状態記録情報のユーザ名称の配列です。
     */
    protected String[] setubiStateUserNm;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 初期情報取得要求電文
     */
    InitInfoGetRsltMsgBO(AbstractCsMessage requestMessage) {

        super(requestMessage);

    }


    /**
     * <p>[概 要] 設備状態記録件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態記録件数
     */
    public int getSetubiStateCount() {

        return setubiStateCount;
    }


    /**
     * <p>[概 要] 設備状態記録情報のスナップグループ管理ＩＤの配列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態記録情報のスナップグループ管理ＩＤの配列
     */
    public long[] getSetubiStateSnapGId() {

        return setubiStateSnapGId;
    }


    /**
     * <p>[概 要] 設備状態記録情報のスナップ種別の配列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態記録情報のスナップ種別の配列
     */
    public String[] getSetubiStateSnapSbt() {

        return setubiStateSnapSbt;
    }


    /**
     * <p>[概 要] 設備状態記録情報のスナップ種別名称の配列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態記録情報のスナップ種別名称の配列
     */
    public String[] getSetubiStateSnapSbtNm() {

        return setubiStateSnapSbtNm;
    }


    /**
     * <p>[概 要] 設備状態記録情報の保護区分の配列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態記録情報の保護区分の配列
     */
    public int[] getSetubiStateHogoKbn() {

        return setubiStateHogoKbn;
    }


    /**
     * <p>[概 要] 設備状態記録情報の記録日時の配列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態記録情報の記録日時の配列
     */
    public String[] getSetubiStateKirokuMdt() {

        return setubiStateKirokuMdt;
    }


    /**
     * <p>[概 要] 設備状態記録情報の組織アカウント名称の配列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態記録情報の組織アカウント名称の配列
     */
    public String[] getSetubiStateStrNm() {

        return setubiStateStrNm;
    }


    /**
     * <p>[概 要] 設備状態記録情報のユーザ名称の配列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備状態記録情報のユーザ名称の配列
     */
    public String[] getSetubiStateUserNm() {

        return setubiStateUserNm;
    }


    /**
     * <p>[概 要] 設備状態記録件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetubiStateCount 設備状態記録件数
     */
    public void setSetubiStateCount(int newSetubiStateCount) {

        this.setubiStateCount = newSetubiStateCount;
    }


    /**
     * <p>[概 要] 設備状態記録情報のスナップグループ管理ＩＤの配列を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetubiStateSnapGId 設備状態記録情報のスナップグループ管理ＩＤの配列
     */
    public void setSetubiStateSnapGId(long[] newSetubiStateSnapGId) {

        this.setubiStateSnapGId = newSetubiStateSnapGId;
    }


    /**
     * <p>[概 要] 設備状態記録情報のスナップ種別の配列を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetubiStateSnapSbt 設備状態記録情報のスナップ種別の配列
     */
    public void setSetubiStateSnapSbt(String[] newSetubiStateSnapSbt) {

        this.setubiStateSnapSbt = newSetubiStateSnapSbt;
    }


    /**
     * <p>[概 要] 設備状態記録情報のスナップ種別名称の配列を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetubiStateSnapSbtNm 設備状態記録情報のスナップ種別名称の配列
     */
    public void setSetubiStateSnapSbtNm(String[] newSetubiStateSnapSbtNm) {

        this.setubiStateSnapSbtNm = newSetubiStateSnapSbtNm;
    }


    /**
     * <p>[概 要] 設備状態記録情報の保護区分の配列を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetubiStateHogoKbn 設備状態記録情報の保護区分の配列
     */
    public void setSetubiStateHogoKbn(int[] newSetubiStateHogoKbn) {

        this.setubiStateHogoKbn = newSetubiStateHogoKbn;
    }


    /**
     * <p>[概 要] 設備状態記録情報の記録日時の配列を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetubiStateKirokuMdt 設備状態記録情報の記録日時の配列
     */
    public void setSetubiStateKirokuMdt(String[] newSetubiStateKirokuMdt) {

        this.setubiStateKirokuMdt = newSetubiStateKirokuMdt;
    }


    /**
     * <p>[概 要] 設備状態記録情報の組織アカウント名称の配列を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetubiStateStrNm 設備状態記録情報の組織アカウント名称の配列
     */
    public void setSetubiStateStrNm(String[] newSetubiStateStrNm) {

        this.setubiStateStrNm = newSetubiStateStrNm;
    }


    /**
     * <p>[概 要] 設備状態記録情報のユーザ名称の配列を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetubiStateUserNm 設備状態記録情報のユーザ名称の配列
     */
    public void setSetubiStateUserNm(String[] newSetubiStateUserNm) {

        this.setubiStateUserNm = newSetubiStateUserNm;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(super.toString());
        // 項目ダンプ

        // 設備状態記録件数
        sb.append(", setubiStateCount = ");
        sb.append(setubiStateCount);

        // 設備状態記録情報のスナップグループ管理ＩＤの配列
        if (setubiStateSnapGId != null) {
            for (int i = 0; i < setubiStateSnapGId.length; i++) {
                sb.append(", setubiStateSnapGId[");
                sb.append(i);
                sb.append("] = ");
                sb.append(setubiStateSnapGId[i]);
            }
        } else {
            sb.append(", setubiStateSnapGId[] =");
            sb.append(setubiStateSnapGId);
        }

        // 設備状態記録情報のスナップ種別の配列
        if (setubiStateSnapSbt != null) {
            for (int i = 0; i < setubiStateSnapSbt.length; i++) {
                sb.append(", setubiStateSnapSbt[");
                sb.append(i);
                sb.append("] = ");
                sb.append(setubiStateSnapSbt[i]);
            }
        } else {
            sb.append(", setubiStateSnapSbt[] =");
            sb.append(setubiStateSnapSbt);
        }

        // 設備状態記録情報のスナップ種別名称の配列
        if (setubiStateSnapSbtNm != null) {
            for (int i = 0; i < setubiStateSnapSbtNm.length; i++) {
                sb.append(", setubiStateSnapSbtNm[");
                sb.append(i);
                sb.append("] = ");
                sb.append(setubiStateSnapSbtNm[i]);
            }
        } else {
            sb.append(", setubiStateSnapSbtNm[] =");
            sb.append(setubiStateSnapSbtNm);
        }

        // 設備状態記録情報の保護区分の配列
        if (setubiStateHogoKbn != null) {
            for (int i = 0; i < setubiStateHogoKbn.length; i++) {
                sb.append(", setubiStateHogoKbn[");
                sb.append(i);
                sb.append("] = ");
                sb.append(setubiStateHogoKbn[i]);
            }
        } else {
            sb.append(", setubiStateHogoKbn[] =");
            sb.append(setubiStateHogoKbn);
        }

        // 設備状態記録情報の記録日時の配列
        if (setubiStateKirokuMdt != null) {
            for (int i = 0; i < setubiStateKirokuMdt.length; i++) {
                sb.append(", setubiStateKirokuMdt[");
                sb.append(i);
                sb.append("] = ");
                sb.append(setubiStateKirokuMdt[i]);
            }
        } else {
            sb.append(", setubiStateKirokuMdt[] =");
            sb.append(setubiStateKirokuMdt);
        }

        // 設備状態記録情報の組織アカウント名称の配列
        if (setubiStateStrNm != null) {
            for (int i = 0; i < setubiStateStrNm.length; i++) {
                sb.append(", setubiStateStrNm[");
                sb.append(i);
                sb.append("] = ");
                sb.append(setubiStateStrNm[i]);
            }
        } else {
            sb.append(", setubiStateStrNm[] =");
            sb.append(setubiStateStrNm);
        }

        // 設備状態記録情報のユーザ名称の配列
        if (setubiStateUserNm != null) {
            for (int i = 0; i < setubiStateUserNm.length; i++) {
                sb.append(", setubiStateUserNm[");
                sb.append(i);
                sb.append("] = ");
                sb.append(setubiStateUserNm[i]);
            }
        } else {
            sb.append(", setubiStateUserNm[] =");
            sb.append(setubiStateUserNm);
        }

        return sb.toString();
    }
}

/*
 * $Log: InitInfoGetRsltMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */