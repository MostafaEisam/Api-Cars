package com.example.mostafaeisam.apicars.Adapters;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.example.mostafaeisam.apicars.R;
import com.example.mostafaeisam.apicars.classes.Items;
import java.util.List;

public class ItemsAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private List<Items> mitemsList;
    private Context Context;

    public ItemsAdapter(Context context, List <Items> itemsList) {
        this.mitemsList = itemsList;
        this.Context = context;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int viewType) {
        View v = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.row_items, viewGroup , false);
        return new CarHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        CarHolder carHolder = (CarHolder) holder;
        //Items item = mitemsList.get(position);
        //Parse Data to Views
        carHolder.tvCarModel.setText(mitemsList.get(position).getMakeEn());
        carHolder.tvPrice.setText(String.valueOf(mitemsList.get(position).getGetAuctionInfo().getCurrentPrice()) + mitemsList.get(position).getGetAuctionInfo().getCurrencyEn());
        carHolder.tvLot.setText(String.valueOf(mitemsList.get(position).getGetAuctionInfo().getLot()));
        carHolder.tvBid.setText(mitemsList.get(position).getGetAuctionInfo().getBids());
        carHolder.tvTimeLeft.setText(mitemsList.get(position).getGetAuctionInfo().getEndDateEn());
    }

    @Override
    public int getItemCount() {
        return mitemsList.size();
    }

    public class CarHolder extends RecyclerView.ViewHolder{
        public TextView tvCarModel;
        public TextView tvPrice;
        public TextView tvLot;
        public TextView tvBid;
        public TextView tvTimeLeft;
        //public RelativeLayout relativeLayoutBackground;

        public CarHolder(@NonNull View itemView) {
            super(itemView);
            tvCarModel = itemView.findViewById(R.id.tv_carModel);
            tvPrice    = itemView.findViewById(R.id.tv_price);
            tvLot      = itemView.findViewById(R.id.tv_lot);
            tvBid      = itemView.findViewById(R.id.tv_bids);
            tvTimeLeft = itemView.findViewById(R.id.tv_timeLeft);
            //relativeLayoutBackground = itemView.findViewById(R.id.rl_carPhoto);
        }
    }
}
